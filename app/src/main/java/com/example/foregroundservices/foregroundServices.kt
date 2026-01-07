package com.example.foregroundservices

import android.app.Notification
import android.app.Service
import android.content.Intent
import android.os.IBinder
import androidx.core.app.NotificationCompat

class ForegroundServices: Service() {
    override fun onBind(p0: Intent?): IBinder? {
        return null
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        when(intent?.action){
            Actions.START.toString() -> star()
            Actions.STOP.toString() -> stopSelf()

        }
        return START_STICKY
    }

    private fun star(){
        val notification = NotificationCompat.Builder(this, "Foreground_Service")
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("Foreground_Service")
            .setContentText("This is a Foreground Service")
            .build()
            startForeground(1, notification)
    }

    enum class Actions{
        START, STOP
    }
}