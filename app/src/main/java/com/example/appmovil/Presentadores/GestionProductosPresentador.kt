package com.example.appmovil.presentadores

import com.example.appmovil.contratos.ContratoGestionProductos
<<<<<<< HEAD
import com.example.appmovil.modelos.GestionProductosModelo
import com.example.appmovil.modelos.Producto
=======
import com.example.appmovil.modelos.Producto
import com.example.appmovil.modelos.GestionProductosModelo
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632

class GestionProductosPresentador(
    private val vista: ContratoGestionProductos.Vista
) : ContratoGestionProductos.Presentador {

    private val modelo: ContratoGestionProductos.Modelo = GestionProductosModelo()

    override fun cargarProductos() {
        modelo.obtenerProductos { productos ->
            if (productos != null) {
                vista.mostrarProductos(productos)
            } else {
<<<<<<< HEAD
                vista.mostrarError("Error al cargar productos desde el servidor")
=======
                vista.mostrarError("Error al cargar productos")
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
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
<<<<<<< HEAD
            } else {
                // Si falla, mostramos 0
                vista.mostrarEstadisticas(0, 0, 0, 0)
=======
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
            }
        }
    }

    override fun agregarProducto(producto: Producto) {
        modelo.guardarProducto(producto) { success ->
            if (success) {
                vista.mostrarProductoAgregado()
<<<<<<< HEAD
                cargarProductos() // Recargar lista
                cargarEstadisticas() // Recargar contadores
            } else {
                vista.mostrarError("No se pudo guardar el producto")
=======
                cargarProductos()
                cargarEstadisticas()
            } else {
                vista.mostrarError("Error al agregar producto")
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
            }
        }
    }

    override fun actualizarProducto(producto: Producto) {
        modelo.actualizarProducto(producto) { success ->
            if (success) {
                vista.mostrarProductoActualizado()
                cargarProductos()
            } else {
<<<<<<< HEAD
                vista.mostrarError("No se pudo actualizar")
=======
                vista.mostrarError("Error al actualizar producto")
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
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
<<<<<<< HEAD
                vista.mostrarError("No se pudo eliminar")
            }
        }
    }
=======
                vista.mostrarError("Error al eliminar producto")
            }
        }
    }

    override fun cambiarEstadoProducto(idProducto: Int, nuevoEstado: String) {
        // Implementar cambio de estado
    }
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
}