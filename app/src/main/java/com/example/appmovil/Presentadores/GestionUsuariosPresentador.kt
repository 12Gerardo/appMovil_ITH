package com.example.appmovil.presentadores

import com.example.appmovil.contratos.ContratoGestionUsuarios
import com.example.appmovil.modelos.Usuario

class GestionUsuariosPresentador(
    private val vista: ContratoGestionUsuarios.Vista
) : ContratoGestionUsuarios.Presentador {

    private val modelo: ContratoGestionUsuarios.Modelo = GestionUsuariosModelo()

    override fun cargarUsuarios() {
        modelo.obtenerUsuarios { usuarios ->
            if (usuarios != null) {
                vista.mostrarUsuarios(usuarios)
            } else {
                vista.mostrarError("Error al cargar usuarios")
            }
        }
    }

    override fun cargarEstadisticas() {
        modelo.obtenerEstadisticas { stats ->
            if (stats != null) {
                vista.mostrarEstadisticas(
                    total = stats["total"] ?: 0,
                    activos = stats["activos"] ?: 0,
                    administradores = stats["administradores"] ?: 0,
                    inactivos = stats["inactivos"] ?: 0
                )
            }
        }
    }

    override fun agregarUsuario(usuario: Usuario) {
        modelo.guardarUsuario(usuario) { success ->
            if (success) {
                vista.mostrarUsuarioAgregado()
                cargarUsuarios()
                cargarEstadisticas()
            } else {
                vista.mostrarError("Error al agregar usuario")
            }
        }
    }

    override fun actualizarUsuario(usuario: Usuario) {
        modelo.actualizarUsuario(usuario) { success ->
            if (success) {
                vista.mostrarUsuarioActualizado()
                cargarUsuarios()
            } else {
                vista.mostrarError("Error al actualizar usuario")
            }
        }
    }

    override fun eliminarUsuario(idUsuario: Int) {
        modelo.eliminarUsuario(idUsuario) { success ->
            if (success) {
                vista.mostrarUsuarioEliminado()
                cargarUsuarios()
                cargarEstadisticas()
            } else {
                vista.mostrarError("Error al eliminar usuario")
            }
        }
    }

    override fun cambiarEstadoUsuario(idUsuario: Int, nuevoEstado: String) {
        // Implementar cambio de estado
    }

    override fun cambiarRolUsuario(idUsuario: Int, nuevoRol: String) {
        // Implementar cambio de rol
    }
}

class GestionUsuariosModelo : ContratoGestionUsuarios.Modelo {
    override fun obtenerUsuarios(callback: (List<Usuario>?) -> Unit) {
        val usuarios = listOf(
            Usuario(1, "Mariana", "López", "20240001", "mariana@ith.edu.mx", "mariana", "vendedor", 1, "Sistemas"),
            Usuario(2, "Carlos", "Rodríguez", "20240002", "carlos@ith.edu.mx", "carlos", "inventario", 1, "Sistemas"),
            Usuario(3, "Ana", "García", "20240003", "ana@ith.edu.mx", "ana", "admin", 1, "Sistemas")
        )
        callback(usuarios)
    }

    override fun obtenerEstadisticas(callback: (Map<String, Int>?) -> Unit) {
        val stats = mapOf(
            "total" to 25,
            "activos" to 23,
            "administradores" to 3,
            "inactivos" to 2
        )
        callback(stats)
    }

    override fun guardarUsuario(usuario: Usuario, callback: (Boolean) -> Unit) {
        callback(true)
    }

    override fun actualizarUsuario(usuario: Usuario, callback: (Boolean) -> Unit) {
        callback(true)
    }

    override fun eliminarUsuario(idUsuario: Int, callback: (Boolean) -> Unit) {
        callback(true)
    }
}