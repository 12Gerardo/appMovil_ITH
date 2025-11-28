package com.example.appmovil.contratos

import com.example.appmovil.modelos.ProductoCarrito

interface ContratoCarrito {
    interface Vista {
        fun cargarCarrito(productos: List<ProductoCarrito>)
        fun actualizarTotal(total: Double)
        fun mostrarMensaje(mensaje: String)
    }

    interface Presentador {
        fun cargarCarrito()
        fun actualizarCantidad(productoId: Int, nuevaCantidad: Int)
        fun eliminarProducto(productoId: Int)
        fun calcularTotal()
        fun realizarPedido()
    }

    interface Modelo {
        fun obtenerCarrito(): List<ProductoCarrito>
        fun actualizarProductoCarrito(productoId: Int, nuevaCantidad: Int)
        fun eliminarProductoCarrito(productoId: Int)
        fun limpiarCarrito()
    }
}