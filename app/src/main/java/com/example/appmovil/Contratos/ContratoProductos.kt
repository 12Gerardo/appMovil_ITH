package com.example.appmovil.contratos

import com.example.appmovil.modelos.Producto

interface ContratoProductos {
    interface Vista {
        fun cargarProductos(productos: List<Producto>)
        fun mostrarError(mensaje: String)
        fun mostrarProductoAgregado(producto: Producto) // ya la usabas en ProductosFragment
    }

    interface Presentador {
        fun cargarProductos()
        fun cargarProductosPorCategoria(categoriaId: Int)
        fun agregarAlCarrito(producto: Producto, cantidad: Int)
    }

    interface Modelo {
        fun obtenerProductos(callback: (List<Producto>?) -> Unit)
        fun obtenerProductosWeb(callback: (List<Producto>?) -> Unit)
        fun guardarEnCarrito(producto: Producto, cantidad: Int)
    }
}
