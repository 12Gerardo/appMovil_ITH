package com.example.appmovil.presentadores

import com.example.appmovil.contratos.ContratoGestionProveedores
import com.example.appmovil.modelos.Proveedor2

class GestionProveedoresPresentador(
    private val vista: ContratoGestionProveedores.Vista
) : ContratoGestionProveedores.Presentador {

    private val modelo: ContratoGestionProveedores.Modelo = GestionProveedoresModelo()

    override fun cargarProveedores() {
        modelo.obtenerProveedores { proveedores ->
            if (proveedores != null) {
                vista.mostrarProveedores(proveedores)
            } else {
                vista.mostrarError("Error al cargar proveedores")
            }
        }
    }

    override fun cargarEstadisticas() {
        modelo.obtenerEstadisticas { stats ->
            if (stats != null) {
                vista.mostrarEstadisticas(
                    total = stats["total"] ?: 0,
                    activos = stats["activos"] ?: 0,
                    totalProductos = stats["totalProductos"] ?: 0
                )
            }
        }
    }

    override fun agregarProveedor(proveedor2: Proveedor2) {
        modelo.guardarProveedor(proveedor2) { success ->
            if (success) {
                vista.mostrarProveedorAgregado()
                cargarProveedores()
                cargarEstadisticas()
            } else {
                vista.mostrarError("Error al agregar proveedor")
            }
        }
    }

    override fun actualizarProveedor(proveedor2: Proveedor2) {
        modelo.actualizarProveedor(proveedor2) { success ->
            if (success) {
                vista.mostrarProveedorActualizado()
                cargarProveedores()
            } else {
                vista.mostrarError("Error al actualizar proveedor")
            }
        }
    }

    override fun eliminarProveedor(idProveedor: Int) {
        modelo.eliminarProveedor(idProveedor) { success ->
            if (success) {
                vista.mostrarProveedorEliminado()
                cargarProveedores()
                cargarEstadisticas()
            } else {
                vista.mostrarError("Error al eliminar proveedor")
            }
        }
    }

    override fun cambiarEstadoProveedor(idProveedor: Int, nuevoEstado: String) {
        // Implementar cambio de estado
    }
}

class GestionProveedoresModelo : ContratoGestionProveedores.Modelo {
    override fun obtenerProveedores(callback: (List<Proveedor2>?) -> Unit) {
        val proveedores = listOf(
            Proveedor2(1, "Juan Pérez", "Distribuidora ABC", "555-1234", "juan@abc.com", "Calle 123", "activo", "2024-01-01", 15),
            Proveedor2(2, "María García", "Alimentos XYZ", "555-5678", "maria@xyz.com", "Avenida 456", "activo", "2024-01-01", 20)
        )
        callback(proveedores)
    }

    override fun obtenerEstadisticas(callback: (Map<String, Int>?) -> Unit) {
        val stats = mapOf(
            "total" to 12,
            "activos" to 10,
            "totalProductos" to 35
        )
        callback(stats)
    }

    override fun guardarProveedor(proveedor2: Proveedor2, callback: (Boolean) -> Unit) {
        callback(true)
    }

    override fun actualizarProveedor(proveedor2: Proveedor2, callback: (Boolean) -> Unit) {
        callback(true)
    }

    override fun eliminarProveedor(idProveedor: Int, callback: (Boolean) -> Unit) {
        callback(true)
    }
}