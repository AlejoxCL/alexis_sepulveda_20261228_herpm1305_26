package com.example.alexis_sepulveda_20261228_herpm1305_26

import android.content.Context
import android.graphics.Bitmap
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

/** Convierte cada conductor en una fila con foto, nombre y viajes del mes. */
class ConductorAdapter(
    private val context: Context,
    private val conductores: List<Conductor>
) : BaseAdapter() {

    /** Fotos tomadas con la cámara. Clave: id del conductor. */
    private var fotos: Map<Int, Bitmap> = emptyMap()

    private class ViewHolder(vista: View) {
        val foto: ImageView = vista.findViewById(R.id.fotoConductor)
        val nombre: TextView = vista.findViewById(R.id.nombreConductor)
        val viajes: TextView = vista.findViewById(R.id.viajesConductor)
    }

    fun mostrarFotos(nuevas: Map<Int, Bitmap>) {
        fotos = nuevas
        notifyDataSetChanged()
    }

    override fun getCount(): Int = conductores.size

    override fun getItem(position: Int): Conductor = conductores[position]

    override fun getItemId(position: Int): Long = conductores[position].id.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val vista = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.elemento_conductor, parent, false)
            .also { it.tag = ViewHolder(it) }
        val holder = vista.tag as ViewHolder

        val conductor = getItem(position)
        holder.nombre.text = conductor.nombre
        holder.viajes.text = context.getString(R.string.viajes_mes, conductor.viajes)

        // Se prefiere la foto de la cámara; si no existe, el retrato incluido en la app
        val foto = fotos[conductor.id]
        if (foto != null) holder.foto.setImageBitmap(foto)
        else holder.foto.setImageResource(conductor.imagen)
        holder.foto.contentDescription = context.getString(R.string.desc_foto, conductor.nombre)
        return vista
    }
}
