package com.example.alexis_sepulveda_20261228_herpm1305_26

import android.content.ContentResolver
import android.content.ContentUris
import android.content.ContentValues
import android.graphics.Bitmap
import android.net.Uri
import android.os.Environment
import android.provider.MediaStore
import android.util.Size
import java.io.IOException

/**
 * Acceso a MediaStore: crea, elimina y lee las fotos de los conductores.
 * Las fotos pertenecen a esta app, por lo que desde Android 10 no se necesita
 * ningún permiso de almacenamiento.
 */
class FotosMediaStore(private val resolver: ContentResolver) {

    companion object {
        // Queda como Pictures/MiViaje/ y es visible en la galería del teléfono
        val CARPETA = "${Environment.DIRECTORY_PICTURES}/MiViaje/"
        private const val PREFIJO = "conductor_"
        private val COLECCION: Uri =
            MediaStore.Images.Media.getContentUri(MediaStore.VOLUME_EXTERNAL_PRIMARY)
    }

    /** ESCRITURA: reserva un registro en MediaStore y devuelve la URI donde se guardará la foto. */
    fun crear(conductor: Conductor): Uri? {
        val nombreArchivo = "$PREFIJO${conductor.id}_${System.currentTimeMillis()}.jpg"
        val datos = ContentValues().apply {
            put(MediaStore.Images.Media.DISPLAY_NAME, nombreArchivo)
            put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
            put(MediaStore.Images.Media.RELATIVE_PATH, CARPETA)
        }
        return resolver.insert(COLECCION, datos)
    }

    /** Borra el registro reservado cuando el usuario cancela la captura. */
    fun eliminar(uri: Uri) {
        resolver.delete(uri, null, null)
    }

    /** LECTURA: busca la foto más reciente de cada conductor. Clave: id del conductor. */
    fun ultimasFotos(): Map<Int, Uri> {
        val columnas = arrayOf(
            MediaStore.Images.Media._ID,
            MediaStore.Images.Media.DISPLAY_NAME
        )
        val filtro = "${MediaStore.Images.Media.RELATIVE_PATH} = ? AND " +
            "${MediaStore.Images.Media.DISPLAY_NAME} LIKE ?"
        val valores = arrayOf(CARPETA, "$PREFIJO%")
        // El _ID crece con cada registro: el mayor corresponde a la foto más nueva
        val orden = "${MediaStore.Images.Media._ID} DESC"

        val fotos = mutableMapOf<Int, Uri>()
        resolver.query(COLECCION, columnas, filtro, valores, orden)?.use { cursor ->
            val colId = cursor.getColumnIndexOrThrow(MediaStore.Images.Media._ID)
            val colNombre = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DISPLAY_NAME)
            while (cursor.moveToNext()) {
                val idConductor = cursor.getString(colNombre)
                    .removePrefix(PREFIJO).substringBefore('_').toIntOrNull() ?: continue
                if (idConductor !in fotos) {
                    fotos[idConductor] = ContentUris.withAppendedId(COLECCION, cursor.getLong(colId))
                }
            }
        }
        return fotos
    }

    /** Miniatura de la foto, o null si el archivo no se puede leer. */
    fun miniatura(uri: Uri, lado: Int): Bitmap? = try {
        resolver.loadThumbnail(uri, Size(lado, lado), null)
    } catch (e: IOException) {
        null
    }
}
