package com.example.appmovil.modelos

import com.example.appmovil.contratos.ContratoGestionProductos


class GestionProductosModelo : ContratoGestionProductos.Modelo {
    override fun obtenerProductos(callback: (List<Producto>?) -> Unit) {
        // Datos de ejemplo
        val productos = listOf(
            Producto(1, "Café Americano", "Café negro", 25.0, 50, null, "si", 1, "Bebidas"),
            Producto(2, "Sandwich Jamón", "Sandwich de jamón y queso", 35.0, 20, null, "si", 2, "Comidas")
        )
        callback(productos)
    }

    override fun obtenerEstadisticas(callback: (Map<String, Int>?) -> Unit) {
        val stats = mapOf(
            "total" to 45,
            "activos" to 40,
            "stockBajo" to 5,
            "sinStock" to 2
        )
        callback(stats)
    }

    override fun guardarProducto(producto: Producto, callback: (Boolean) -> Unit) {
        // Simular guardado
        callback(true)
    }

    override fun actualizarProducto(producto: Producto, callback: (Boolean) -> Unit) {
        // Simular actualización
        callback(true)
    }

    override fun eliminarProducto(idProducto: Int, callback: (Boolean) -> Unit) {
        // Simular eliminación
        callback(true)
    }
}