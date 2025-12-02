package com.example.appmovil.contratos

import com.example.appmovil.modelos.RespuestaLogin

interface ContratoLogin {
<<<<<<< HEAD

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
=======
    interface Vista {
        fun mostrarLoginExitoso(usuario: RespuestaLogin)
        fun mostrarErrorLogin(mensaje: String)
    }

    interface Presentador {
        fun login(alias: String, contrasena: String)
    }

>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
    interface Modelo {
        fun loginUsuario(alias: String, contrasena: String, callback: (RespuestaLogin?) -> Unit)
    }
}