package com.example.appmovil.modelos

data class ProductoCarrito(
    val id_producto: Int,
    val nombre: String,
    val precio: Double,
    val cantidad: Int,
    val imagen_url: String?,
    val subtotal: Double
)