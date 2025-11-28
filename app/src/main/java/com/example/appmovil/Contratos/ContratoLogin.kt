package com.example.appmovil.contratos

import com.example.appmovil.modelos.RespuestaLogin

interface ContratoLogin {

    interface Vista {
        fun mostrarLoginExitoso(respuesta: RespuestaLogin)
        fun mostrarErrorLogin(mensaje: String)

        // Métodos de navegación
        fun irAPantallaPrincipal()
        fun irARegistro()
    }

    interface Presentador {
        fun realizarLogin(alias: String, pass: String)
    }

    // ✅ ESTO FALTABA PARA QUE LoginModelo NO MARQUE ERROR
    interface Modelo {
        fun loginUsuario(alias: String, contrasena: String, callback: (RespuestaLogin?) -> Unit)
    }
}