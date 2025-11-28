package com.example.appmovil.modelos

data class Proveedor2(
    val id_proveedor: Int,
    val nombre: String,
    val empresa: String,
    val telefono: String,
    val email: String,
    val direccion: String,
    val estado: String,
    val fecha_registro: String,
    val total_productos: Int = 0
)