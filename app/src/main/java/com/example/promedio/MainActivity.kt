package com.example.promedio

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.promedio.Contrato.ContratoInscripcion
import com.example.promedio.Presentador.PresentadorInscripcion
import android.content.Intent
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity(), ContratoInscripcion.Vista {
    private lateinit var presentador: PresentadorInscripcion
    private lateinit var etNombre: EditText
    private lateinit var etMatricula: EditText
    private lateinit var etPromedio: EditText
    private lateinit var spCarrera: Spinner
    private lateinit var btnCalcular: Button
    private lateinit var tvError: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNombre = findViewById(R.id.etNombre)
        etMatricula = findViewById(R.id.etMatricula)
        etPromedio = findViewById(R.id.etPromedio)
        spCarrera = findViewById(R.id.spCarrera)
        btnCalcular = findViewById(R.id.btnCalcular)


        presentador = PresentadorInscripcion(this)

        val carreras = listOf(
            "Ingeniería en TI",
            "Diseño Grafico",
            "Administración",
            "Contabilidad",
            "Gastronomia"
        )
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, carreras)
        spCarrera.adapter = adapter

        btnCalcular.setOnClickListener {
            presentador.procesarInscripcion(
                etMatricula.text.toString(),
                etNombre.text.toString(),
                etPromedio.text.toString(),
                spCarrera.selectedItem.toString()
            )
        }
    }

    override fun mostrarError(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }

    override fun irAResultado(nombre: String, carrera: String, promedio: Float, monto: Float) {
        val intent = Intent(this, ResultadoActivity::class.java).apply {
            putExtra("nombre", nombre)
            putExtra("carrera", carrera)
            putExtra("promedio", promedio)
            putExtra("monto", monto)
        }
        startActivity(intent)
    }

    override fun onResume() {
        super.onResume()
        etNombre.text.clear()
        etMatricula.text.clear()
        etPromedio.text.clear()
        spCarrera.setSelection(0)
    }

}
