package com.example.promedio.Contrato

interface ContratoInscripcion {
    interface Modelo {
        fun calcularMontoFinal(promedio: Float): Float
        fun validarDatos(matricula: String, nombre: String, promedio: String): Boolean
    }

    interface Vista {
        fun mostrarError(msg: String)
        fun irAResultado(nombre: String, carrera: String, promedio: Float, monto: Float)
    }

    interface Presentador {
        fun procesarInscripcion(matricula: String, nombre: String, promedio: String, carrera: String)
    }
}
