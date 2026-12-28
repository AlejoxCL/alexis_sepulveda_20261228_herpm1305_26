package com.example.alexis_sepulveda_20261228_herpm1305_26

import androidx.annotation.DrawableRes

/** Conductor destacado del mes. La imagen se usa mientras no exista una foto tomada con la cámara. */
data class Conductor(
    val id: Int,
    val nombre: String,
    val viajes: Int,
    @DrawableRes val imagen: Int
)

/** Datos de ejemplo (personas ficticias), ordenados de mayor a menor cantidad de viajes. */
object Destacados {
    const val MES = "diciembre de 2026"

    val conductores: List<Conductor> = listOf(
        Conductor(1, "Camila Rojas", 214, R.drawable.conductor_camila),
        Conductor(2, "Matías Fuentes", 198, R.drawable.conductor_matias),
        Conductor(3, "Valentina Soto", 187, R.drawable.conductor_valentina),
        Conductor(4, "Diego Morales", 176, R.drawable.conductor_diego),
        Conductor(5, "Fernanda Muñoz", 163, R.drawable.conductor_fernanda),
        Conductor(6, "Joaquín Herrera", 151, R.drawable.conductor_joaquin)
    )
}
