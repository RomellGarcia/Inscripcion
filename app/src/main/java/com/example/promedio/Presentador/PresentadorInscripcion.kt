package com.example.promedio.Presentador

import com.example.promedio.Contrato.ContratoInscripcion
import com.example.promedio.Modelo.ModeloInscripcion

class PresentadorInscripcion (private val vista: ContratoInscripcion.Vista) : ContratoInscripcion.Presentador {
    private val modelo: ContratoInscripcion.Modelo = ModeloInscripcion()

    override fun procesarInscripcion(matricula: String, nombre: String, promedio: String, carrera: String) {
        if (!modelo.validarDatos(matricula, nombre, promedio)) {
            vista.mostrarError("Datos invalidos. Verifique los campos.")
            return
        }

        try {
            val prom = promedio.toFloat()
            val montoFinal = modelo.calcularMontoFinal(prom)
            vista.irAResultado(nombre, carrera, prom, montoFinal)
        } catch (e: Exception) {
            vista.mostrarError("Error al procesar: ${e.message}")
        }
    }
}