package com.example.promedio

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.Locale

class ResultadoActivity : AppCompatActivity() {

    private lateinit var tvNombre: TextView
    private lateinit var tvCarrera: TextView
    private lateinit var tvPromedio: TextView
    private lateinit var tvDescuento: TextView
    private lateinit var tvTotal: TextView
    private lateinit var btnRegresar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        tvNombre = findViewById(R.id.tvNombre)
        tvCarrera = findViewById(R.id.tvCarrera)
        tvPromedio = findViewById(R.id.tvPromedio)
        tvDescuento = findViewById(R.id.tvDescuento)
        tvTotal = findViewById(R.id.tvTotal)
        btnRegresar = findViewById(R.id.btnRegresar)

        val nombre = intent.getStringExtra("nombre")
        val carrera = intent.getStringExtra("carrera")
        val promedio = intent.getFloatExtra("promedio", 0f)
        val montoBase = 1500f // ejemplo de monto base, cámbialo si tienes otro

        val descuentoPorcentaje = when {
            promedio >= 9.5f -> 0.4f
            promedio >= 8.5f -> 0.2f
            else -> 0f
        }

        val montoDescuento = montoBase * descuentoPorcentaje
        val montoFinal = montoBase - montoDescuento

        val formato = NumberFormat.getCurrencyInstance(Locale("es", "MX"))

        tvNombre.text = nombre
        tvCarrera.text = carrera
        tvPromedio.text = "%.2f".format(promedio)
        tvDescuento.text = "${(descuentoPorcentaje * 100).toInt()}%"
        tvTotal.text = formato.format(montoFinal)

        btnRegresar.setOnClickListener { finish() }
    }
}
