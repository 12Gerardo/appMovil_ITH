package com.example.appmovil.contratos

import com.example.appmovil.modelos.Usuario

interface ContratoGestionUsuarios {
    interface Vista {
        fun mostrarUsuarios(usuarios: List<Usuario>)
        fun mostrarEstadisticas(total: Int, activos: Int, administradores: Int, inactivos: Int)
        fun mostrarError(mensaje: String)
        fun mostrarUsuarioAgregado()
        fun mostrarUsuarioActualizado()
        fun mostrarUsuarioEliminado()
    }

    interface Presentador {
        fun cargarUsuarios()
        fun cargarEstadisticas()
        fun agregarUsuario(usuario: Usuario)
        fun actualizarUsuario(usuario: Usuario)
        fun eliminarUsuario(idUsuario: Int)
        fun cambiarEstadoUsuario(idUsuario: Int, nuevoEstado: String)
        fun cambiarRolUsuario(idUsuario: Int, nuevoRol: String)
    }

    interface Modelo {
        fun obtenerUsuarios(callback: (List<Usuario>?) -> Unit)
        fun obtenerEstadisticas(callback: (Map<String, Int>?) -> Unit)
        fun guardarUsuario(usuario: Usuario, callback: (Boolean) -> Unit)
        fun actualizarUsuario(usuario: Usuario, callback: (Boolean) -> Unit)
        fun eliminarUsuario(idUsuario: Int, callback: (Boolean) -> Unit)
    }
}