package com.soumith.reminder.notification

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.work.*
import com.soumith.reminder.MainActivity
import com.soumith.reminder.R
import com.soumith.reminder.data.local.ReminderDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit
import java.util.concurrent.TimeUnit

class ReminderWorker(
    private val context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {
    
    override suspend fun doWork(): Result = withContext(Dispatchers.IO) {
        val taskId = inputData.getLong("TASK_ID", -1L)
        if (taskId == -1L) return@withContext Result.failure()
        
        val database = ReminderDatabase.getDatabase(context)
        val task = database.taskDao().getTaskByIdOnce(taskId)
        
        if (task != null && !task.isCompleted) {
            showNotification(
                taskId = task.id,
                title = task.title,
                description = task.description
            )
        }
        
        Result.success()
    }
    
    private fun showNotification(taskId: Long, title: String, description: String) {
        createNotificationChannel()
        
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            putExtra("TASK_ID", taskId)
        }
        
        val pendingIntent = PendingIntent.getActivity(
            context,
            taskId.toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle(title)
            .setContentText(description)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_REMINDER)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .build()
        
        if (ActivityCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            NotificationManagerCompat.from(context).notify(taskId.toInt(), notification)
        }
    }
    
    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = context.getString(R.string.notification_channel_name)
            val descriptionText = context.getString(R.string.notification_channel_description)
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel(CHANNEL_ID, name, importance).apply {
                description = descriptionText
            }
            
            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
    
    companion object {
        private const val CHANNEL_ID = "reminder_channel"
        private const val WORK_TAG = "reminder_work"
        
        fun scheduleReminder(context: Context, taskId: Long, reminderTime: LocalDateTime) {
            val now = LocalDateTime.now()
            val delay = ChronoUnit.MILLIS.between(now, reminderTime)
            
            if (delay <= 0) return // Don't schedule past reminders
            
            val inputData = Data.Builder()
                .putLong("TASK_ID", taskId)
                .build()
            
            val workRequest = OneTimeWorkRequestBuilder<ReminderWorker>()
                .setInitialDelay(delay, TimeUnit.MILLISECONDS)
                .setInputData(inputData)
                .addTag("$WORK_TAG$taskId")
                .build()
            
            WorkManager.getInstance(context).enqueueUniqueWork(
                "reminder_$taskId",
                ExistingWorkPolicy.REPLACE,
                workRequest
            )
        }
        
        fun cancelReminder(context: Context, taskId: Long) {
            WorkManager.getInstance(context).cancelUniqueWork("reminder_$taskId")
        }
    }
}
