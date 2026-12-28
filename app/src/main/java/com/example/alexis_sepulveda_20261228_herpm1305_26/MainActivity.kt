package com.example.alexis_sepulveda_20261228_herpm1305_26

import android.content.Intent
import android.os.Bundle
import android.view.View

/**
 * Pantalla inicial: menú de botones para acceder a cada funcionalidad.
 * Proyecto: alexis_sepulveda_20261228_herpm1305_26
 * Autor: Alexis Sepúlveda
 */
class MainActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mostrarPantalla(R.layout.activity_main, conFlecha = false)

        abrirAlPresionar(R.id.btnAnimacion, AnimacionActivity::class.java)
        abrirAlPresionar(R.id.btnVideo, VideoActivity::class.java)
        abrirAlPresionar(R.id.btnConductores, ConductoresActivity::class.java)
        abrirAlPresionar(R.id.btnCaptura, CapturaActivity::class.java)
        abrirAlPresionar(R.id.btnGrafico, GraficoActivity::class.java)
    }

    private fun abrirAlPresionar(idBoton: Int, destino: Class<*>) {
        findViewById<View>(idBoton).setOnClickListener {
            startActivity(Intent(this, destino))
        }
    }
}
