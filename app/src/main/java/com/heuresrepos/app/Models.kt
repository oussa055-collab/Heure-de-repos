package com.heuresrepos.app

data class Periode(
    val id: String,
    val debut: String,   // "2026-06-01"
    val fin: String,
    val poste: String    // "Matin", "Nuit", "ApresMidi"
)

data class Config(
    val posteActuel: String = "Nuit",
    val prochainSamedi: String = "2026-12-20",
    val heureNotifVendredi: String = "21:00",
    val heureRappelSamedi: String = "13:00",
    val heuresParJour: Int = 8
)
