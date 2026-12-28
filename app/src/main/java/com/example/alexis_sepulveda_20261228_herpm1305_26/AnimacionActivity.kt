package com.example.alexis_sepulveda_20261228_herpm1305_26

import android.graphics.drawable.AnimationDrawable
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView

/** Animación cuadro a cuadro de un auto en viaje, más un efecto de sonido (bocina). */
class AnimacionActivity : BaseActivity() {

    private lateinit var animacion: AnimationDrawable
    private lateinit var btnAnimar: Button
    private var bocina: MediaPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mostrarPantalla(R.layout.activity_animacion)

        // La imagen tiene como fondo la lista de fotogramas animacion_auto.xml
        val imagen = findViewById<ImageView>(R.id.imgAuto)
        imagen.setBackgroundResource(R.drawable.animacion_auto)
        animacion = imagen.background as AnimationDrawable

        btnAnimar = findViewById(R.id.btnAnimar)
        btnAnimar.setOnClickListener { alternarAnimacion() }
        imagen.setOnClickListener { alternarAnimacion() }
        findViewById<Button>(R.id.btnBocina).setOnClickListener { tocarBocina() }
    }

    // La animación parte en onStart: en onCreate la imagen todavía no está en pantalla
    override fun onStart() {
        super.onStart()
        bocina = MediaPlayer.create(this, R.raw.bocina)
        animacion.start()
        actualizarBoton()
    }

    override fun onStop() {
        super.onStop()
        animacion.stop()
        // Libera la memoria y el decodificador de audio
        bocina?.release()
        bocina = null
    }

    private fun alternarAnimacion() {
        if (animacion.isRunning) animacion.stop() else animacion.start()
        actualizarBoton()
    }

    private fun actualizarBoton() {
        btnAnimar.setText(if (animacion.isRunning) R.string.detener else R.string.iniciar)
    }

    private fun tocarBocina() {
        bocina?.let {
            it.seekTo(0)
            it.start()
        }
    }
}
