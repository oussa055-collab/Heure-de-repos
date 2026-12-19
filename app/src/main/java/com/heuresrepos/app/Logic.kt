package com.heuresrepos.app

import java.time.LocalDate
import java.time.format.DateTimeFormatter

object Logic {
    private val fmtAffichage = DateTimeFormatter.ofPattern("dd/MM/yy")

    private val joursFR = mapOf(
        1 to "lundi", 2 to "mardi", 3 to "mercredi", 4 to "jeudi",
        5 to "vendredi", 6 to "samedi", 7 to "dimanche"
    )

    /**
     * Génère la ligne des 2h hebdomadaires.
     * La date écrite est TOUJOURS la date d'entrée au travail (le samedi).
     * - Nuit + samedi travaillé : samedi [date] de 04h00 a 06h00 (les 2h sont prises dimanche matin, mais la date reste samedi)
     * - Nuit + samedi repos : samedi [date] de 20h00 a 22h00 (le dimanche)
     * - Après-midi + travaillé : samedi [date] de 20h00 a 22h00
     * - Après-midi + repos : samedi [date] de 12h00 a 14h00 (le dimanche)
     * - Matin : rien (manuel)
     */
    fun ligne2hHebdo(poste: String, samediTravaille: Boolean, samedi: LocalDate): String? {
        val dateStr = samedi.format(fmtAffichage)
        return when (poste) {
            "Matin" -> null
            "Nuit" -> if (samediTravaille)
                "samedi $dateStr de 04h00 a 06h00"
            else
                "samedi $dateStr de 20h00 a 22h00"
            "ApresMidi" -> if (samediTravaille)
                "samedi $dateStr de 20h00 a 22h00"
            else
                "samedi $dateStr de 12h00 a 14h00"
            else -> null
        }
    }

    fun plageExceptionnel(poste: String): Pair<String, String> = when (poste) {
        "Matin" -> "13h00" to "14h00"
        "Nuit" -> "05h00" to "06h00"
        "ApresMidi" -> "21h00" to "22h00"
        else -> "00h00" to "01h00"
    }

    fun ligneExceptionnel(poste: String, date: LocalDate): String {
        val jour = joursFR[date.dayOfWeek.value]!!
        val dateStr = date.format(fmtAffichage)
        val (d, f) = plageExceptionnel(poste)
        return "$jour $dateStr de $d a $f"
    }

    fun posteSuivant(poste: String): String = when (poste) {
        "Matin" -> "Nuit"
        "Nuit" -> "ApresMidi"
        "ApresMidi" -> "Matin"
        else -> "Nuit"
    }

    fun heuresLigne(ligne: String): Int {
        val regex = Regex("""de (\d{2})h00 a (\d{2})h00""")
        val m = regex.find(ligne) ?: return 0
        val (a, b) = m.destructured
        val debut = a.toInt()
        val fin = b.toInt()
        return if (fin >= debut) fin - debut else (24 - debut + fin)
    }

    fun ligneValide(ligne: String): Boolean =
        Regex("""^(lundi|mardi|mercredi|jeudi|vendredi|samedi|dimanche) \d{2}/\d{2}/\d{2} de \d{2}h00 a \d{2}h00$""")
            .matches(ligne.trim())
}
