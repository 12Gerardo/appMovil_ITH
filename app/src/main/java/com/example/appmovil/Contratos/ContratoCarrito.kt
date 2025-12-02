package com.example.appmovil.contratos

import com.example.appmovil.modelos.ProductoCarrito

interface ContratoCarrito {
    interface Vista {
<<<<<<< HEAD
        // Estas son las funciones OBLIGATORIAS que el Fragment debe tener
        fun mostrarCarrito(productos: List<ProductoCarrito>)
        fun actualizarTotal(total: Double)
        fun mostrarError(mensaje: String)
        fun mostrarMensaje(mensaje: String) // ✅ Agregamos esta que te faltaba
        fun mostrarPedidoRealizado()
=======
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
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
    }

    interface Modelo {
        fun obtenerCarrito(): List<ProductoCarrito>
        fun actualizarProductoCarrito(productoId: Int, nuevaCantidad: Int)
        fun eliminarProductoCarrito(productoId: Int)
        fun limpiarCarrito()
    }
<<<<<<< HEAD

    interface Presentador {
        fun cargarCarrito()
        fun actualizarCantidad(productoId: Int, nuevaCantidad: Int)
        fun eliminarProducto(productoId: Int)
        fun realizarPedido()
    }
=======
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
}