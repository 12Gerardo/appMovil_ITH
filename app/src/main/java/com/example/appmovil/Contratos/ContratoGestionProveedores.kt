package com.example.appmovil.contratos

import com.example.appmovil.modelos.Proveedor2

interface ContratoGestionProveedores {
    interface Vista {
        fun mostrarProveedores(proveedores: List<Proveedor2>)
        fun mostrarEstadisticas(total: Int, activos: Int, totalProductos: Int)
        fun mostrarError(mensaje: String)
        fun mostrarProveedorAgregado()
        fun mostrarProveedorActualizado()
        fun mostrarProveedorEliminado()
    }

    interface Presentador {
        fun cargarProveedores()
        fun cargarEstadisticas()
        fun agregarProveedor(proveedor2: Proveedor2)
        fun actualizarProveedor(proveedor2: Proveedor2)
        fun eliminarProveedor(idProveedor: Int)
        fun cambiarEstadoProveedor(idProveedor: Int, nuevoEstado: String)
    }

    interface Modelo {
        fun obtenerProveedores(callback: (List<Proveedor2>?) -> Unit)
        fun obtenerEstadisticas(callback: (Map<String, Int>?) -> Unit)
        fun guardarProveedor(proveedor2: Proveedor2, callback: (Boolean) -> Unit)
        fun actualizarProveedor(proveedor2: Proveedor2, callback: (Boolean) -> Unit)
        fun eliminarProveedor(idProveedor: Int, callback: (Boolean) -> Unit)
    }
}