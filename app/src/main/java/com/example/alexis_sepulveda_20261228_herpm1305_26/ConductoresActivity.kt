package com.example.alexis_sepulveda_20261228_herpm1305_26

import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.widget.ListView
import kotlin.concurrent.thread

/** Listado de conductores destacados. Al tocar uno se abre la cámara para actualizar su foto. */
class ConductoresActivity : BaseActivity() {

    private lateinit var adapter: ConductorAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mostrarPantalla(R.layout.activity_conductores)

        adapter = ConductorAdapter(this, Destacados.conductores)
        findViewById<ListView>(R.id.listaConductores).apply {
            adapter = this@ConductoresActivity.adapter
            setOnItemClickListener { _, _, position, _ ->
                val intent = Intent(this@ConductoresActivity, CapturaActivity::class.java)
                intent.putExtra(CapturaActivity.EXTRA_POSICION, position)
                startActivity(intent)
            }
        }
    }

    // En onStart, para que el listado muestre la foto recién tomada al volver de la captura
    override fun onStart() {
        super.onStart()
        cargarFotos()
    }

    /** Lee MediaStore en un hilo aparte para no congelar la pantalla. */
    private fun cargarFotos() {
        val almacen = FotosMediaStore(applicationContext.contentResolver)
        thread {
            val fotos = mutableMapOf<Int, Bitmap>()
            almacen.ultimasFotos().forEach { (id, uri) ->
                almacen.miniatura(uri, 256)?.let { fotos[id] = it }
            }
            runOnUiThread { if (!isDestroyed) adapter.mostrarFotos(fotos) }
        }
    }
}
