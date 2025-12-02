package com.example.appmovil.contratos

import com.example.appmovil.modelos.Producto
<<<<<<< HEAD
import java.io.File
=======
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632

interface ContratoProductos {
    interface Vista {
        fun cargarProductos(productos: List<Producto>)
        fun mostrarError(mensaje: String)
<<<<<<< HEAD
        fun mostrarProductoAgregado(producto: Producto)
    }

    interface Presentador {
        // ✅ AQUÍ DEFINIMOS LAS FUNCIONES QUE FALTABAN
        fun cargarProductos(categoriaId: Int = 0)
        fun agregarAlCarrito(producto: Producto, cantidad: Int)

    }
}
=======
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
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
