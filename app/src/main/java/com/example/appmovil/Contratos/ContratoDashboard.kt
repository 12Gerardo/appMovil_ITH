package com.example.appmovil.contratos

import com.example.appmovil.modelos.Estadisticas

interface ContratoDashboard {
    interface Vista {
        fun mostrarEstadisticas(estadisticas: Estadisticas)
        fun mostrarError(mensaje: String)
        fun navegarAGestionProductos()
        fun navegarAGestionCategorias()
        fun navegarAGestionProveedores()
        fun navegarAGestionInventario()
        fun navegarAGestionUsuarios()
    }

    interface Presentador {
        fun cargarEstadisticas()
        fun onGestionProductosClick()
        fun onGestionCategoriasClick()
        fun onGestionProveedoresClick()
        fun onGestionInventarioClick()
        fun onGestionUsuariosClick()
    }

    interface Modelo {
        fun obtenerEstadisticas(callback: (Estadisticas?) -> Unit)
    }
}