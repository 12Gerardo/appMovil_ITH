package com.example.appmovil.presentadores

import com.example.appmovil.contratos.ContratoDashboard
import com.example.appmovil.modelos.Estadisticas

class DashboardPresentador(private val vista: ContratoDashboard.Vista) : ContratoDashboard.Presentador {

    private val modelo: ContratoDashboard.Modelo = DashboardModelo()

    override fun cargarEstadisticas() {
        modelo.obtenerEstadisticas { estadisticas ->
            if (estadisticas != null) {
                vista.mostrarEstadisticas(estadisticas)
            } else {
                vista.mostrarError("Error al cargar estadísticas")
            }
        }
    }

    override fun onGestionProductosClick() {
        vista.navegarAGestionProductos()
    }

    override fun onGestionCategoriasClick() {
        vista.navegarAGestionCategorias()
    }

    override fun onGestionProveedoresClick() {
        vista.navegarAGestionProveedores()
    }

    override fun onGestionInventarioClick() {
        vista.navegarAGestionInventario()
    }

    override fun onGestionUsuariosClick() {
        vista.navegarAGestionUsuarios()
    }
}

// Modelo interno para Dashboard
class DashboardModelo : ContratoDashboard.Modelo {
    override fun obtenerEstadisticas(callback: (Estadisticas?) -> Unit) {
        // Datos de ejemplo - luego conectar con API
        val estadisticas = Estadisticas(
            totalProductos = 45,
            productosActivos = 40,
            stockBajo = 5,
            sinStock = 2,
            totalCategorias = 8,
            categoriasActivas = 7,
            totalProveedores = 12,
            proveedoresActivos = 10,
            totalUsuarios = 150,
            usuariosActivos = 145,
            administradores = 3,
            ventasHoy = 23,
            ingresosHoy = 1250.75
        )
        callback(estadisticas)
    }
}