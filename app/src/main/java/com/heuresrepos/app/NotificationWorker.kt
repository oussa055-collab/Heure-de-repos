package com.heuresrepos.app

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.*
import java.time.DayOfWeek
import java.time.Duration
import java.time.LocalDateTime
import java.time.temporal.TemporalAdjusters
import java.util.concurrent.TimeUnit

class NotificationWorker(ctx: Context, params: WorkerParameters) : Worker(ctx, params) {

    override fun doWork(): Result {
        val ctx = applicationContext
        val now = LocalDateTime.now()
        val day = now.dayOfWeek
        val hour = now.hour

        if (day == DayOfWeek.FRIDAY && hour == 21) {
            envoyer(ctx, "Travailles-tu ce samedi ?",
                "Ouvre l'app pour répondre. Poste actuel : " + DataStore(ctx).getConfig().posteActuel)
            planifierRappel(ctx)
        } else if (day == DayOfWeek.SATURDAY && hour == 13) {
            envoyer(ctx, "Rappel : samedi 13h",
                "N'oublie pas de répondre pour les 2h de cette semaine")
        }
        return Result.success()
    }

    private fun envoyer(ctx: Context, titre: String, texte: String) {
        val nm = ctx.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val ch = "heures_repos"
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            nm.createNotificationChannel(
                NotificationChannel(ch, "Heures Repos", NotificationManager.IMPORTANCE_HIGH))
        }
        val notif = NotificationCompat.Builder(ctx, ch)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(titre)
            .setContentText(texte)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()
        nm.notify(1, notif)
    }

    private fun planifierRappel(ctx: Context) {
        val now = LocalDateTime.now()
        val samedi = now.with(TemporalAdjusters.nextOrSame(DayOfWeek.SATURDAY))
            .withHour(13).withMinute(0).withSecond(0)
        val delay = Duration.between(now, samedi).toMillis()
        if (delay > 0) {
            val req = OneTimeWorkRequestBuilder<NotificationWorker>()
                .setInitialDelay(delay, TimeUnit.MILLISECONDS).build()
            WorkManager.getInstance(ctx).enqueue(req)
        }
    }

    companion object {
        fun planifier(ctx: Context) {
            val req = PeriodicWorkRequestBuilder<NotificationWorker>(1, TimeUnit.HOURS).build()
            WorkManager.getInstance(ctx)
                .enqueueUniquePeriodicWork("heures_worker", ExistingPeriodicWorkPolicy.UPDATE, req)
        }
    }
}
