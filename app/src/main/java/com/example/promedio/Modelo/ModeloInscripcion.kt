package com.example.promedio.Modelo

import com.example.promedio.Contrato.ContratoInscripcion

class ModeloInscripcion : ContratoInscripcion.Modelo {
    private val MONTO_BASE = 1500f

    override fun calcularMontoFinal(promedio: Float): Float {
        val descuento = when {
            promedio >= 9.5f -> 0.40f
            promedio >= 8.5f -> 0.20f
            else -> 0.0f
        }
        return MONTO_BASE * (1 - descuento)
    }

    override fun validarDatos(matricula: String, nombre: String, promedio: String): Boolean {
        if (matricula.isBlank() || nombre.isBlank() || promedio.isBlank()) return false
        val prom = promedio.toFloatOrNull() ?: return false
        if (prom < 0f || prom > 10f) return false
        return true
    }
}