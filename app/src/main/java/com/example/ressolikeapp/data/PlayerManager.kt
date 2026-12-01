package com.example.ressolikeapp.data

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem
import com.google.android.exoplayer2.SimpleExoPlayer
import com.example.ressolikeapp.MainActivity
import com.example.ressolikeapp.model.Track

class PlayerManager : Application() {
    private val player by lazy {
        SimpleExoPlayer.Builder(this).build()
    }

    fun play(track: Track) {
        track.blazifyUrl?.let { url ->
            val item = MediaItem.fromUri(url)
            player.apply {
                setMediaItem(item)
                prepare()
                play()
            }
        }
    }

    fun pause() {
        player.playWhenReady = false
    }

    fun resume() {
        player.playWhenReady = true
    }

    fun release() {
        player.release()
    }
}

/** Foreground service so playback continues while the app is backgrounded. */
class MusicService : Service() {
    private lateinit var player: ExoPlayer
    private val NOTIFICATION_ID = 1
    private val CHANNEL_ID = "music_playback"

    override fun onBind(intent: Intent): IBinder? = null

    override fun onStartCommand(intent: Intent, flags: Int, startId: Int): Int {
        createChannel()
        player = SimpleExoPlayer.Builder(this).build()
        startForeground(NOTIFICATION_ID, buildNotification())
        return START_STICKY
    }

    private fun createChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID, "Music Playback", NotificationManager.IMPORTANCE_LOW
            )
            val nm = getSystemService(NotificationManager::class.java)
            nm.createNotificationChannel(channel)
        }
    }

    private fun buildNotification(): android.app.Notification {
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        val pi = PendingIntent.getActivity(this, 0, intent, PendingIntent.FLAG_IMMUTABLE)
        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("RessoLike")
            .setContentText("Playing")
            .setSmallIcon(android.R.drawable.ic_media_play)
            .setContentIntent(pi)
            .build()
    }

    override fun onDestroy() {
        player.release()
        super.onDestroy()
    }
}
