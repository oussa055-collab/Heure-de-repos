package com.heuresrepos.app

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class DataStore(context: Context) {
    private val prefs = context.getSharedPreferences("heures_repos", Context.MODE_PRIVATE)
    private val gson = Gson()

    fun getConfig(): Config = Config(
        posteActuel = prefs.getString("poste_actuel", "Nuit")!!,
        prochainSamedi = prefs.getString("prochain_samedi", "2026-12-20")!!,
        heureNotifVendredi = prefs.getString("heure_notif_vendredi", "21:00")!!,
        heureRappelSamedi = prefs.getString("heure_rappel_samedi", "13:00")!!,
        heuresParJour = prefs.getInt("heures_par_jour", 8)
    )

    fun saveConfig(c: Config) {
        prefs.edit()
            .putString("poste_actuel", c.posteActuel)
            .putString("prochain_samedi", c.prochainSamedi)
            .putString("heure_notif_vendredi", c.heureNotifVendredi)
            .putString("heure_rappel_samedi", c.heureRappelSamedi)
            .putInt("heures_par_jour", c.heuresParJour)
            .apply()
    }

    fun getPeriodes(): MutableList<Periode> {
        val json = prefs.getString("periodes", "[]")!!
        val type = object : TypeToken<MutableList<Periode>>() {}.type
        return gson.fromJson(json, type)
    }

    fun savePeriodes(list: List<Periode>) {
        prefs.edit().putString("periodes", gson.toJson(list)).apply()
    }
}
