package com.android.my_one

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.RemoteViews
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.annotation.RequiresPermission
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.android.my_one.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding
    private lateinit var adapter: UserAdapter

    private val viewModel: MyViewmodel by viewModels()


   // private val viewModel: MyViewmodel by viewModels()
   // private val viewModel: MyViewmodel by activityViewModels()

    val launcher= registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ){ granted->
        if (granted){
            showNotification("Sample Title", "This notification appears when app opens")
        }

    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

       checkNotificationPermission(this)
       createChannel()
        startWorkManager()

       adapter= UserAdapter()
       binding.rec.layoutManager = LinearLayoutManager(this@MainActivity)
       binding.rec.adapter = adapter


       viewModel.getData()

       lifecycleScope.launch {
           repeatOnLifecycle(Lifecycle.State.STARTED){
               viewModel.data.collect { list->
                   adapter.submitList(list)

               }
           }
       }


    }
    private fun startWorkManager() {

        val workRequest = PeriodicWorkRequestBuilder<NotificationWorker>(16, TimeUnit.MINUTES)
            //.setInitialDelay(5, TimeUnit.SECONDS)
            .build()

        WorkManager.getInstance(this).enqueue(workRequest)
    }
    private fun checkNotificationPermission( context : Context) {
         if(Build.VERSION.SDK_INT>= Build.VERSION_CODES.TIRAMISU){
             if (ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
                 == PackageManager.PERMISSION_GRANTED
             ){
                 showNotification("Sample Title", "This notification appears when app opens")
             }else{
                 launcher.launch(Manifest.permission.POST_NOTIFICATIONS)

             }
         }else{
             showNotification("Sample Title", "This notification appears when app opens")
         }
    }

    private fun createChannel() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {//API26 Android 8.0

            val channel = NotificationChannel(
                "sample_channel",
                "Sample Notification",
                NotificationManager.IMPORTANCE_HIGH
            )

            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }
 
    private fun showNotification(title: String, body: String) {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
            != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }

        val intent = Intent(this, MainActivity::class.java)

        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val remoteViews = RemoteViews("com.android.my_one", R.layout.notification_custom)

        remoteViews.setTextViewText(R.id.title, "Rahul")
        remoteViews.setTextViewText(R.id.body, "Hello Vijay")
        remoteViews.setImageViewResource(R.id.profile, R.drawable.ic_launcher_foreground)

        val builder = NotificationCompat.Builder(this, "sample_channel")
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setStyle(NotificationCompat.DecoratedCustomViewStyle())
            .setCustomContentView(remoteViews)
//            .setContentTitle("WorkManager Notification")
//            .setContentText("Notification after 10 seconds")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent)//notification click
            .setAutoCancel(true)//notification click

        val manager = NotificationManagerCompat.from(this)
        manager.notify(2, builder.build())
    }
}