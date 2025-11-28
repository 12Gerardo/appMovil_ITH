package com.example.appmovil.contratos

import com.example.appmovil.modelos.RespuestaLogin

interface ContratoLogin {
    interface Vista {
        fun mostrarLoginExitoso(usuario: RespuestaLogin)
        fun mostrarErrorLogin(mensaje: String)
    }

    interface Presentador {
        fun login(alias: String, contrasena: String)
    }

    interface Modelo {
        fun loginUsuario(alias: String, contrasena: String, callback: (RespuestaLogin?) -> Unit)
    }
}