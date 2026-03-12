package com.android.my_one

import android.Manifest
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.widget.RemoteViews
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.CoroutineWorker
import androidx.work.Worker
import androidx.work.WorkerParameters

class NotificationWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(
                applicationContext,
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            return Result.failure()
        }

        val pendingIntent = PendingIntent.getActivity(
            applicationContext,
            0,//Identifier for this PendingIntent. If requestCode is same → Android may reuse the PendingIntent.
            Intent(applicationContext, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                  //If PendingIntent already exists → update it with new data. or //Intent cannot be modified by other apps.
        )
        val remoteViews = RemoteViews("com.android.my_one", R.layout.notification_custom)

        remoteViews.setTextViewText(R.id.title, "Rahul")
        remoteViews.setTextViewText(R.id.body, "Hello Vijay")
        remoteViews.setImageViewResource(R.id.profile, R.drawable.ic_launcher_foreground)

        val builder = NotificationCompat.Builder(applicationContext, "sample_channel")
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setStyle(NotificationCompat.DecoratedCustomViewStyle())
            .setCustomContentView(remoteViews)
//            .setContentTitle("WorkManager Notification")
//            .setContentText("Notification after 10 seconds")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent)//notification click
            .setAutoCancel(true)//notification click

        val manager = NotificationManagerCompat.from(applicationContext)
        manager.notify(2, builder.build())

        return Result.success()
    }
}