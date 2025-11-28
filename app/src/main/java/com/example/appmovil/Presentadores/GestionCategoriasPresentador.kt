package com.example.appmovil.presentadores

import com.example.appmovil.contratos.ContratoGestionCategorias
import com.example.appmovil.modelos.Categoria2

class GestionCategoriasPresentador(
    private val vista: ContratoGestionCategorias.Vista
) : ContratoGestionCategorias.Presentador {

    private val modelo: ContratoGestionCategorias.Modelo = GestionCategoriasModelo()

    override fun cargarCategorias() {
        modelo.obtenerCategorias { categorias ->
            if (categorias != null) {
                vista.mostrarCategorias(categorias)
            } else {
                vista.mostrarError("Error al cargar categorías")
            }
        }
    }

    override fun cargarEstadisticas() {
        modelo.obtenerEstadisticas { stats ->
            if (stats != null) {
                vista.mostrarEstadisticas(
                    total = stats["total"] ?: 0,
                    activas = stats["activas"] ?: 0,
                    totalProductos = stats["totalProductos"] ?: 0
                )
            }
        }
    }

    override fun agregarCategoria(categoria2: Categoria2) {
        modelo.guardarCategoria(categoria2) { success ->
            if (success) {
                vista.mostrarCategoriaAgregada()
                cargarCategorias()
                cargarEstadisticas()
            } else {
                vista.mostrarError("Error al agregar categoría")
            }
        }
    }

    override fun actualizarCategoria(categoria2: Categoria2) {
        modelo.actualizarCategoria(categoria2) { success ->
            if (success) {
                vista.mostrarCategoriaActualizada()
                cargarCategorias()
            } else {
                vista.mostrarError("Error al actualizar categoría")
            }
        }
    }

    override fun eliminarCategoria(idCategoria: Int) {
        modelo.eliminarCategoria(idCategoria) { success ->
            if (success) {
                vista.mostrarCategoriaEliminado()
                cargarCategorias()
                cargarEstadisticas()
            } else {
                vista.mostrarError("Error al eliminar categoría")
            }
        }
    }

    override fun cambiarEstadoCategoria(idCategoria: Int, nuevoEstado: String) {
        // Implementar cambio de estado
    }
}

class GestionCategoriasModelo : ContratoGestionCategorias.Modelo {
    override fun obtenerCategorias(callback: (List<Categoria2>?) -> Unit) {
        val categoria2s = listOf(
            Categoria2(1, "Bebidas Calientes", "Cafés, tés, chocolate", "activo", "2024-01-01", 15),
            Categoria2(2, "Comidas", "Platillos principales", "activo", "2024-01-01", 20),
            Categoria2(3, "Postres", "Dulces y postres", "activo", "2024-01-01", 10)
        )
        callback(categoria2s)
    }

    override fun obtenerEstadisticas(callback: (Map<String, Int>?) -> Unit) {
        val stats = mapOf(
            "total" to 8,
            "activas" to 7,
            "totalProductos" to 45
        )
        callback(stats)
    }

    override fun guardarCategoria(categoria2: Categoria2, callback: (Boolean) -> Unit) {
        callback(true)
    }

    override fun actualizarCategoria(categoria2: Categoria2, callback: (Boolean) -> Unit) {
        callback(true)
    }

    override fun eliminarCategoria(idCategoria: Int, callback: (Boolean) -> Unit) {
        callback(true)
    }
}