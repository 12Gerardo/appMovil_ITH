package com.example.appmovil.modelos

data class RespuestaCategorias(
    val success: Boolean,
    val message: String,
    val data: DataCategorias?
)

data class DataCategorias(
    val categoria2s: List<Categoria2>,
    val total: Int
)

data class Categoria(
    val id_categoria: Int,
    val nombre: String,
    val descripcion: String?,
    val icono: String?,
    val orden: Int,
    val estado: String
)