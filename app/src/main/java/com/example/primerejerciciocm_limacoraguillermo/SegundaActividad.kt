package com.example.primerejerciciocm_limacoraguillermo

import android.media.MediaPlayer
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SegundaActividad : AppCompatActivity() {

    private var mediaPlayer: MediaPlayer? =null
    private var position: Int=0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_segunda_actividad)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val textoSegundaactuvidad = findViewById<TextView>(R.id.tvTextosegundaactividad)







    }

    override fun onStart() {
        super.onStart()
        mediaPlayer = MediaPlayer.create(this,R.raw.super_mario)
    }

    override fun onResume() {
        super.onResume()
        mediaPlayer?.start()
        mediaPlayer?.seekTo(position)
    }

    override fun onPause() {
        super.onPause()
        mediaPlayer?.let { player ->
            player.pause()
            position=player.currentPosition
        }
    }

    override fun onStop() {
        super.onStop()
        mediaPlayer?.stop()
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        mediaPlayer=null
    }

    override fun onRestart() {
        super.onRestart()
    }



}