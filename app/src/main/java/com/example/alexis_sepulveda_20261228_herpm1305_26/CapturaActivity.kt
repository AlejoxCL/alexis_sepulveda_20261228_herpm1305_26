package com.example.alexis_sepulveda_20261228_herpm1305_26

import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ImageView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts

/** Toma una foto del conductor elegido con la cámara y la guarda en MediaStore. */
class CapturaActivity : BaseActivity() {

    companion object {
        const val EXTRA_POSICION = "POSICION"
        private const val ESTADO_URI = "uri_pendiente"
        private const val LADO_VISTA_PREVIA = 1024
    }

    /**
     * Contrato TakePicture (intent ACTION_IMAGE_CAPTURE con EXTRA_OUTPUT). Se agregan de forma
     * explícita los permisos temporales para que la app de cámara escriba en la URI.
     */
    private class TomarFoto : ActivityResultContracts.TakePicture() {
        override fun createIntent(context: Context, input: Uri): Intent =
            super.createIntent(context, input).apply {
                clipData = ClipData.newRawUri("", input)
                addFlags(
                    Intent.FLAG_GRANT_READ_URI_PERMISSION or
                        Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                )
            }
    }

    private lateinit var almacen: FotosMediaStore
    private lateinit var selector: Spinner
    private lateinit var vistaPrevia: ImageView
    private lateinit var tvEstado: TextView

    /** URI reservada mientras la app de cámara está abierta. */
    private var uriPendiente: Uri? = null

    private val camara = registerForActivityResult(TomarFoto()) { guardada ->
        val uri = uriPendiente
        uriPendiente = null
        if (guardada) {
            Toast.makeText(this, R.string.foto_guardada, Toast.LENGTH_SHORT).show()
        } else if (uri != null) {
            // Se canceló la captura: se borra el registro vacío
            almacen.eliminar(uri)
            Toast.makeText(this, R.string.foto_cancelada, Toast.LENGTH_SHORT).show()
        }
        mostrarFotoActual()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mostrarPantalla(R.layout.activity_captura)

        almacen = FotosMediaStore(contentResolver)
        uriPendiente = savedInstanceState?.getString(ESTADO_URI)?.let { Uri.parse(it) }

        vistaPrevia = findViewById(R.id.imgVistaPrevia)
        tvEstado = findViewById(R.id.tvEstado)
        selector = findViewById(R.id.selectorConductor)
        selector.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            Destacados.conductores.map { it.nombre }
        )
        // Si se llegó desde el listado, el conductor ya viene elegido
        if (savedInstanceState == null) {
            selector.setSelection(intent.getIntExtra(EXTRA_POSICION, 0))
        }
        selector.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p: AdapterView<*>?, v: View?, position: Int, id: Long) {
                mostrarFotoActual()
            }

            override fun onNothingSelected(p: AdapterView<*>?) = Unit
        }

        findViewById<Button>(R.id.btnTomarFoto).setOnClickListener { tomarFoto() }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(ESTADO_URI, uriPendiente?.toString())
    }

    private fun conductorElegido(): Conductor =
        Destacados.conductores[selector.selectedItemPosition]

    private fun tomarFoto() {
        val uri = almacen.crear(conductorElegido())
        if (uri == null) {
            Toast.makeText(this, R.string.error_guardar, Toast.LENGTH_LONG).show()
            return
        }
        uriPendiente = uri
        try {
            camara.launch(uri)
        } catch (e: ActivityNotFoundException) {
            // El teléfono no tiene una app de cámara
            almacen.eliminar(uri)
            uriPendiente = null
            Toast.makeText(this, R.string.sin_camara, Toast.LENGTH_LONG).show()
        }
    }

    /** Muestra la última foto guardada del conductor o, si no hay, su retrato inicial. */
    private fun mostrarFotoActual() {
        val conductor = conductorElegido()
        val foto = almacen.ultimasFotos()[conductor.id]
            ?.let { almacen.miniatura(it, LADO_VISTA_PREVIA) }
        if (foto != null) {
            vistaPrevia.setImageBitmap(foto)
            tvEstado.text = getString(R.string.estado_con_foto, FotosMediaStore.CARPETA)
        } else {
            vistaPrevia.setImageResource(conductor.imagen)
            tvEstado.setText(R.string.estado_sin_foto)
        }
        vistaPrevia.contentDescription = getString(R.string.desc_foto, conductor.nombre)
    }
}
