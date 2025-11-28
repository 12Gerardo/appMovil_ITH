package com.example.appmovil.presentadores

import com.example.appmovil.contratos.ContratoGestionProductos
import com.example.appmovil.modelos.Producto
import com.example.appmovil.modelos.GestionProductosModelo

class GestionProductosPresentador(
    private val vista: ContratoGestionProductos.Vista
) : ContratoGestionProductos.Presentador {

    private val modelo: ContratoGestionProductos.Modelo = GestionProductosModelo()

    override fun cargarProductos() {
        modelo.obtenerProductos { productos ->
            if (productos != null) {
                vista.mostrarProductos(productos)
            } else {
                vista.mostrarError("Error al cargar productos")
            }
        }
    }

    override fun cargarEstadisticas() {
        modelo.obtenerEstadisticas { stats ->
            if (stats != null) {
                vista.mostrarEstadisticas(
                    total = stats["total"] ?: 0,
                    activos = stats["activos"] ?: 0,
                    stockBajo = stats["stockBajo"] ?: 0,
                    sinStock = stats["sinStock"] ?: 0
                )
            }
        }
    }

    override fun agregarProducto(producto: Producto) {
        modelo.guardarProducto(producto) { success ->
            if (success) {
                vista.mostrarProductoAgregado()
                cargarProductos()
                cargarEstadisticas()
            } else {
                vista.mostrarError("Error al agregar producto")
            }
        }
    }

    override fun actualizarProducto(producto: Producto) {
        modelo.actualizarProducto(producto) { success ->
            if (success) {
                vista.mostrarProductoActualizado()
                cargarProductos()
            } else {
                vista.mostrarError("Error al actualizar producto")
            }
        }
    }

    override fun eliminarProducto(idProducto: Int) {
        modelo.eliminarProducto(idProducto) { success ->
            if (success) {
                vista.mostrarProductoEliminado()
                cargarProductos()
                cargarEstadisticas()
            } else {
                vista.mostrarError("Error al eliminar producto")
            }
        }
    }

    override fun cambiarEstadoProducto(idProducto: Int, nuevoEstado: String) {
        // Implementar cambio de estado
    }
}