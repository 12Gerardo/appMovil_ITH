package com.example.appmovil.modelos

data class MovimientoInventario(
    val id_movimiento: Int,
    val id_producto: Int,
    val nombre_producto: String,
    val tipo_movimiento: String, // "entrada", "salida", "ajuste"
    val cantidad: Int,
    val stock_anterior: Int,
    val stock_nuevo: Int,
    val fecha_movimiento: String,
    val usuario: String,
    val motivo: String? = null
)