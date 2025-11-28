package com.example.appmovil.presentadores

import com.example.appmovil.contratos.ContratoLogin
import com.example.appmovil.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginPresentador(private val vista: ContratoLogin.Vista) : ContratoLogin.Presentador {

    private val apiService = RetrofitClient.apiService // ✅ NUEVO

    override fun login(alias: String, contrasena: String) {
        if (alias.isEmpty() || contrasena.isEmpty()) {
            vista.mostrarErrorLogin("Por favor completa todos los campos")
            return
        }

        // ✅ USAR API REAL
        val call = apiService.login(alias, contrasena)

        call.enqueue(object : Callback<com.example.appmovil.modelos.RespuestaLogin> {
            override fun onResponse(call: Call<com.example.appmovil.modelos.RespuestaLogin>, response: Response<com.example.appmovil.modelos.RespuestaLogin>) {
                if (response.isSuccessful && response.body() != null) {
                    val respuesta = response.body()!!
                    if (respuesta.success) {
                        vista.mostrarLoginExitoso(respuesta)
                    } else {
                        vista.mostrarErrorLogin(respuesta.message ?: "Error en el login")
                    }
                } else {
                    vista.mostrarErrorLogin("Error en el servidor")
                }
            }

            override fun onFailure(call: Call<com.example.appmovil.modelos.RespuestaLogin>, t: Throwable) {
                vista.mostrarErrorLogin("Error de conexión: ${t.message}")
            }
        })
    }
}