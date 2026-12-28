package com.example.alexis_sepulveda_20261228_herpm1305_26

import android.os.Bundle
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.github.mikephil.charting.charts.HorizontalBarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.github.mikephil.charting.formatter.ValueFormatter

/** Gráfico de barras (MPAndroidChart) con los conductores con más viajes en el mes. */
class GraficoActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mostrarPantalla(R.layout.activity_grafico)
        findViewById<TextView>(R.id.tvTituloGrafico).text =
            getString(R.string.grafico_mes, Destacados.MES)
        cargarGrafico(findViewById(R.id.graficoViajes))
    }

    private fun cargarGrafico(grafico: HorizontalBarChart) {
        // El gráfico horizontal dibuja de abajo hacia arriba: orden ascendente deja al 1.º arriba
        val conductores = Destacados.conductores.sortedBy { it.viajes }
        val oscuro = ContextCompat.getColor(this, R.color.texto)

        // Una barra por conductor: x = posición, y = cantidad de viajes
        val barras = conductores.mapIndexed { i, c -> BarEntry(i.toFloat(), c.viajes.toFloat()) }
        val serie = BarDataSet(barras, getString(R.string.serie_viajes)).apply {
            color = ContextCompat.getColor(this@GraficoActivity, R.color.petroleo)
            valueTextSize = 14f
            valueTextColor = oscuro
            valueFormatter = object : ValueFormatter() {
                override fun getFormattedValue(value: Float): String = value.toInt().toString()
            }
        }

        grafico.apply {
            // Nombres de los conductores
            xAxis.apply {
                valueFormatter = IndexAxisValueFormatter(conductores.map { it.nombre })
                position = XAxis.XAxisPosition.BOTTOM
                granularity = 1f
                labelCount = conductores.size
                textSize = 13f
                textColor = oscuro
                setDrawGridLines(false)
                setDrawAxisLine(false)
            }
            // La escala parte en cero para no exagerar las diferencias
            axisLeft.axisMinimum = 0f
            axisRight.axisMinimum = 0f
            axisLeft.isEnabled = false
            axisRight.isEnabled = false
            legend.isEnabled = false
            description.isEnabled = false
            setFitBars(true)
            setExtraOffsets(8f, 0f, 32f, 0f)
            setScaleEnabled(false)
            isHighlightPerTapEnabled = false
            isHighlightPerDragEnabled = false
            contentDescription = conductores.reversed()
                .joinToString { "${it.nombre}: ${it.viajes} viajes" }
            // Los datos van al final: al asignarlos, el gráfico calcula escala, bordes y etiquetas
            data = BarData(serie).apply { barWidth = 0.6f }
            animateY(900)
        }
    }
}
