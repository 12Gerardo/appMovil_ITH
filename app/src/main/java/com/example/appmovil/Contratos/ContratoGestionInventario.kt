package com.example.appmovil.contratos

import com.example.appmovil.modelos.MovimientoInventario
import com.example.appmovil.modelos.Producto

interface ContratoGestionInventario {

    interface Vista {
        fun mostrarMovimientos(movimientos: List<MovimientoInventario>)
        fun mostrarEstadisticas(totalProductos: Int, stockBajo: Int, sinStock: Int, valorTotal: Double)
        fun mostrarError(mensaje: String)
        fun mostrarMovimientoRegistrado()
        fun mostrarProductosParaMovimiento(productos: List<Producto>)
    }

    interface Presentador {
        fun cargarMovimientos()
        fun cargarEstadisticas()
        fun registrarMovimiento(productoId: Int, tipo: String, cantidad: Int, motivo: String)
    }

    interface Modelo {
        fun obtenerMovimientos(callback: (List<MovimientoInventario>?) -> Unit)
        fun obtenerEstadisticas(callback: (Map<String, Any>?) -> Unit)
        fun registrarMovimiento(productoId: Int, tipo: String, cantidad: Int, motivo: String, callback: (Boolean) -> Unit)
        fun obtenerProductos(callback: (List<Producto>?) -> Unit)
    }
}