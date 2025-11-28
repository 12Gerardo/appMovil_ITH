
package com.example.appmovil.modelos

/**
 * Respuesta del servidor que contiene la lista de carreras
 */
data class RespuestaCarreras(
    val success: Boolean,
    val data: List<Carrera>
)

/**
 * Objeto individual de carrera (para llenar el Spinner)
 */
data class Carrera(
    val id_carrera: Int,
    val nombre_carrera: String
) {
    // Esta función toString() es la que usa el Spinner para mostrar el texto
    override fun toString(): String {
        return nombre_carrera
    }
}