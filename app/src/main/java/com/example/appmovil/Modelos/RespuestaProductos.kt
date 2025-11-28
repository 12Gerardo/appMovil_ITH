package com.example.appmovil.modelos

data class RespuestaProductos(
    val success: Boolean,
    val message: String,
    val data: DataProductos?
)

data class DataProductos(
    val productos: List<Producto>,
    val total: Int
)