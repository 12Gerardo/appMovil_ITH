package com.example.appmovil.modelos

data class RespuestaRegistro(
    val success: Boolean,
    val message: String,
    val id_venta: Int? = null
)