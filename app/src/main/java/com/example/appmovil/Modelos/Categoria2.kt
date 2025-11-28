package com.example.appmovil.modelos

data class Categoria2(
    val id_categoria: Int,
    val nombre: String,
    val descripcion: String,
    val estado: String,
    val fecha_registro: String,
    val total_productos: Int = 0
)