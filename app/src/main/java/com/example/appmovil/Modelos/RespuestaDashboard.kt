package com.example.appmovil.modelos

data class RespuestaDashboard(
    val success: Boolean,
    val message: String,
    val data: DataDashboard?
)

data class DataDashboard(
    val estadisticas: EstadisticasData
)

data class EstadisticasData(
    val total_productos: Int,
    val total_proveedores: Int,
    val total_categorias: Int,
    val ventas_hoy: Int,
    val monto_hoy: Double,
    val stock_bajo: Int
)