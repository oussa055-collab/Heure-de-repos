package com.heuresrepos.app

import android.content.Context
import java.io.File

object FileManager {
    private const val FILENAME = "heures_repos.txt"

    fun file(context: Context): File =
        File(context.getExternalFilesDir(null), FILENAME)

    fun lire(context: Context): MutableList<String> {
        val f = file(context)
        if (!f.exists()) f.createNewFile()
        return f.readLines().toMutableList()
    }

    fun ecrire(context: Context, lignes: List<String>) {
        file(context).writeText(lignes.joinToString("\n"))
    }

    fun ajouter(context: Context, ligne: String) {
        val f = file(context)
        f.appendText((if (f.length() > 0) "\n" else "") + ligne)
    }

    fun supprimer(context: Context, indices: Set<Int>) {
        val lignes = lire(context).toMutableList()
        indices.sortedDescending().forEach {
            if (it < lignes.size) lignes.removeAt(it)
        }
        ecrire(context, lignes)
    }

    fun totalHeures(context: Context): Int =
        lire(context).sumOf { Logic.heuresLigne(it) }
}
