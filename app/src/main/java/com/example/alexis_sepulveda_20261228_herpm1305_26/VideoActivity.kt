package com.example.alexis_sepulveda_20261228_herpm1305_26

import android.net.Uri
import android.os.Bundle
import android.widget.MediaController
import android.widget.Toast
import android.widget.VideoView

/** Reproduce el video res/raw/viaje_privado.mp4 con controles de reproducción. */
class VideoActivity : BaseActivity() {

    companion object {
        private const val ESTADO_POSICION = "posicion_video"
    }

    private lateinit var video: VideoView
    private lateinit var controles: MediaController
    private var posicion = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mostrarPantalla(R.layout.activity_video)
        posicion = savedInstanceState?.getInt(ESTADO_POSICION) ?: 0

        video = findViewById(R.id.videoViaje)

        // Controles: pausar, reproducir, adelantar y retroceder
        controles = MediaController(this)
        controles.setAnchorView(video)
        video.setMediaController(controles)

        video.setOnErrorListener { _, _, _ ->
            Toast.makeText(this, R.string.error_video, Toast.LENGTH_LONG).show()
            true
        }
        video.setOnCompletionListener { controles.show(0) }
    }

    override fun onStart() {
        super.onStart()
        video.setVideoURI(Uri.parse("android.resource://$packageName/${R.raw.viaje_privado}"))
        video.seekTo(posicion)
        video.start()
    }

    // Guarda el punto de reproducción para retomarlo al volver o al girar el teléfono
    override fun onPause() {
        super.onPause()
        posicion = video.currentPosition
        video.pause()
        controles.hide()
    }

    override fun onStop() {
        super.onStop()
        video.stopPlayback()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(ESTADO_POSICION, posicion)
    }
}
