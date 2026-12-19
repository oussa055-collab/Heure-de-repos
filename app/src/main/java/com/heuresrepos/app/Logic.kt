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
     * @param poste "Matin", "Nuit", "ApresMidi"
     * @param samediTravaille true = travaille le samedi, false = samedi repos
     * @param samedi Date du samedi de la semaine concernée
     */
    fun ligne2hHebdo(poste: String, samediTravaille: Boolean, samedi: LocalDate): String? {
        val dateSamedi = samedi.format(fmtAffichage)
        val dimanche = samedi.plusDays(1)
        val dateDimanche = dimanche.format(fmtAffichage)

        return when (poste) {
            "Matin" -> null  // jamais auto (manuel)

            "Nuit" -> {
                if (samediTravaille) {
                    // Entrée samedi soir 22h, les 2h dimanche matin 04h-06h
                    // Date de la ligne = date d'entrée = samedi
                    "samedi $dateSamedi de 04h00 a 06h00"
                } else {
                    // Samedi repos → travail dimanche 14h-22h → 2h dimanche 20h-22h
                    "dimanche $dateDimanche de 20h00 a 22h00"
                }
            }

            "ApresMidi" -> {
                if (samediTravaille) {
                    // Entrée samedi 14h, 2h samedi 20h-22h
                    "samedi $dateSamedi de 20h00 a 22h00"
                } else {
                    // Samedi repos → 2h dimanche 12h-14h
                    "dimanche $dateDimanche de 12h00 a 14h00"
                }
            }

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
