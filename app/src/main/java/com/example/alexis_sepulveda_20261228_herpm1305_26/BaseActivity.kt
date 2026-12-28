package com.example.alexis_sepulveda_20261228_herpm1305_26

import android.graphics.Color
import android.view.View
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.annotation.LayoutRes
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

/** Comportamiento común de las ventanas: barra superior, flecha para volver y márgenes. */
abstract class BaseActivity : AppCompatActivity() {

    protected fun mostrarPantalla(@LayoutRes layout: Int, conFlecha: Boolean = true) {
        enableEdgeToEdge(SystemBarStyle.dark(Color.TRANSPARENT))
        setContentView(layout)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(conFlecha)

        // Evita que el contenido quede debajo de las barras del sistema
        ViewCompat.setOnApplyWindowInsetsListener(findViewById<View>(R.id.main)) { v, insets ->
            val barras = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            v.setPadding(barras.left, 0, barras.right, barras.bottom)
            toolbar.setPadding(0, barras.top, 0, 0)
            insets
        }
    }
}
