package com.example.appmovil.contratos

import com.example.appmovil.modelos.ProductoCarrito

interface ContratoCarrito {
    interface Vista {
        // Estas son las funciones OBLIGATORIAS que el Fragment debe tener
        fun mostrarCarrito(productos: List<ProductoCarrito>)
        fun actualizarTotal(total: Double)
        fun mostrarError(mensaje: String)
        fun mostrarMensaje(mensaje: String) // ✅ Agregamos esta que te faltaba
        fun mostrarPedidoRealizado()
    }

    interface Modelo {
        fun obtenerCarrito(): List<ProductoCarrito>
        fun actualizarProductoCarrito(productoId: Int, nuevaCantidad: Int)
        fun eliminarProductoCarrito(productoId: Int)
        fun limpiarCarrito()
    }

    interface Presentador {
        fun cargarCarrito()
        fun actualizarCantidad(productoId: Int, nuevaCantidad: Int)
        fun eliminarProducto(productoId: Int)
        fun realizarPedido()
    }
}