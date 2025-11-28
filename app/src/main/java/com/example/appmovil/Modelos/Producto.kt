package com.example.appmovil.modelos

data class Producto(
    val id_producto: Int,
    val nombre: String,
    val descripcion: String?,
    val precio_venta: Double,  // ← importante: precio_venta, no solo "precio"
    val stock: Int,
    val imagen_url: String?,
    val disponible: String,    // ← "si" o "no"
    val id_categoria: Int,
    val categoria_nombre: String?
)