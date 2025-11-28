package com.example.appmovil.contratos

import com.example.appmovil.modelos.Producto

interface ContratoGestionProductos {
    interface Vista {
        fun mostrarProductos(productos: List<Producto>)
        fun mostrarEstadisticas(total: Int, activos: Int, stockBajo: Int, sinStock: Int)
        fun mostrarError(mensaje: String)

        // Acciones de éxito
        fun mostrarProductoAgregado()
        fun mostrarProductoActualizado()
        fun mostrarProductoEliminado()
    }

    interface Presentador {
        fun cargarProductos()
        fun cargarEstadisticas()
        fun agregarProducto(producto: Producto)
        fun actualizarProducto(producto: Producto)
        fun eliminarProducto(idProducto: Int)
    }

    interface Modelo {
        fun obtenerProductos(callback: (List<Producto>?) -> Unit)
        // Para estadísticas simples, podemos calcularlas de la lista,
        // pero dejemos la función por si haces un PHP específico luego.
        fun obtenerEstadisticas(callback: (Map<String, Int>?) -> Unit)

        fun guardarProducto(producto: Producto, callback: (Boolean) -> Unit)
        fun actualizarProducto(producto: Producto, callback: (Boolean) -> Unit)
        fun eliminarProducto(idProducto: Int, callback: (Boolean) -> Unit)


    }
}