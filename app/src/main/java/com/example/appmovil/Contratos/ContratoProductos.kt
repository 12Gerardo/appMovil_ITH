package com.example.appmovil.contratos

import com.example.appmovil.modelos.Producto
import java.io.File

interface ContratoProductos {
    interface Vista {
        fun cargarProductos(productos: List<Producto>)
        fun mostrarError(mensaje: String)
        fun mostrarProductoAgregado(producto: Producto)
    }

    interface Presentador {
        // ✅ AQUÍ DEFINIMOS LAS FUNCIONES QUE FALTABAN
        fun cargarProductos(categoriaId: Int = 0)
        fun agregarAlCarrito(producto: Producto, cantidad: Int)

    }
}