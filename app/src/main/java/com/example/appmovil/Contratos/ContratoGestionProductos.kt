package com.example.appmovil.contratos

import com.example.appmovil.modelos.Producto

interface ContratoGestionProductos {
    interface Vista {
        fun mostrarProductos(productos: List<Producto>)
        fun mostrarEstadisticas(total: Int, activos: Int, stockBajo: Int, sinStock: Int)
        fun mostrarError(mensaje: String)
<<<<<<< HEAD

        // Acciones de éxito
=======
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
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
<<<<<<< HEAD
=======
        fun cambiarEstadoProducto(idProducto: Int, nuevoEstado: String)
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
    }

    interface Modelo {
        fun obtenerProductos(callback: (List<Producto>?) -> Unit)
<<<<<<< HEAD
        // Para estadísticas simples, podemos calcularlas de la lista,
        // pero dejemos la función por si haces un PHP específico luego.
        fun obtenerEstadisticas(callback: (Map<String, Int>?) -> Unit)

        fun guardarProducto(producto: Producto, callback: (Boolean) -> Unit)
        fun actualizarProducto(producto: Producto, callback: (Boolean) -> Unit)
        fun eliminarProducto(idProducto: Int, callback: (Boolean) -> Unit)


=======
        fun obtenerEstadisticas(callback: (Map<String, Int>?) -> Unit)
        fun guardarProducto(producto: Producto, callback: (Boolean) -> Unit)
        fun actualizarProducto(producto: Producto, callback: (Boolean) -> Unit)
        fun eliminarProducto(idProducto: Int, callback: (Boolean) -> Unit)
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
    }
}