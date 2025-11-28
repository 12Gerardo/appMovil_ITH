package com.example.appmovil.modelos

data class Estadisticas(
    val totalProductos: Int,
    val productosActivos: Int,
    val stockBajo: Int,
    val sinStock: Int,
    val totalCategorias: Int,
    val categoriasActivas: Int,
    val totalProveedores: Int,
    val proveedoresActivos: Int,
    val totalUsuarios: Int,
    val usuariosActivos: Int,
    val administradores: Int,
    val ventasHoy: Int,
    val ingresosHoy: Double
)