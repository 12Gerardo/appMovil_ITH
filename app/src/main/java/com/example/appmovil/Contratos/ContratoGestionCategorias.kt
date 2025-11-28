package com.example.appmovil.contratos

import com.example.appmovil.modelos.Categoria2

interface ContratoGestionCategorias {
    interface Vista {
        fun mostrarCategorias(categoria2s: List<Categoria2>)
        fun mostrarEstadisticas(total: Int, activas: Int, totalProductos: Int)
        fun mostrarError(mensaje: String)
        fun mostrarCategoriaAgregada()
        fun mostrarCategoriaActualizada()
        fun mostrarCategoriaEliminada()
        fun mostrarCategoriaEliminado()
    }

    interface Presentador {
        fun cargarCategorias()
        fun cargarEstadisticas()
        fun agregarCategoria(categoria2: Categoria2)

        fun actualizarCategoria(categoria2: Categoria2)
        fun eliminarCategoria(idCategoria: Int)
        fun cambiarEstadoCategoria(idCategoria: Int, nuevoEstado: String)
    }

    interface Modelo {
        fun obtenerCategorias(callback: (List<Categoria2>?) -> Unit)
        fun obtenerEstadisticas(callback: (Map<String, Int>?) -> Unit)
        fun guardarCategoria(categoria2: Categoria2, callback: (Boolean) -> Unit)
        fun actualizarCategoria(categoria2: Categoria2, callback: (Boolean) -> Unit)
        fun eliminarCategoria(idCategoria: Int, callback: (Boolean) -> Unit)
    }
}