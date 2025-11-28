package com.example.appmovil.presentadores

import android.content.Context
import com.example.appmovil.contratos.ContratoLogin
import com.example.appmovil.modelos.RespuestaLogin
import com.example.appmovil.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

// ✅ MODIFICADO: Constructor ahora acepta (vista, context)
class LoginPresentador(
    private val vista: ContratoLogin.Vista,
    private val context: Context
) : ContratoLogin.Presentador {

    private val apiService = RetrofitClient.apiService

    // ✅ MODIFICADO: Renombrado a realizarLogin
    override fun realizarLogin(alias: String, pass: String) {
        if (alias.isEmpty() || pass.isEmpty()) {
            vista.mostrarErrorLogin("Por favor completa todos los campos")
            return
        }

        val call = apiService.login(alias, pass)

        call.enqueue(object : Callback<RespuestaLogin> {
            override fun onResponse(call: Call<RespuestaLogin>, response: Response<RespuestaLogin>) {
                if (response.isSuccessful && response.body() != null) {
                    val respuesta = response.body()!!
                    if (respuesta.success) {
                        vista.mostrarLoginExitoso(respuesta)
                    } else {
                        vista.mostrarErrorLogin(respuesta.message ?: "Error en el login")
                    }
                } else {
                    vista.mostrarErrorLogin("Error en el servidor: ${response.code()}")
                }
            }

            override fun onFailure(call: Call<RespuestaLogin>, t: Throwable) {
                vista.mostrarErrorLogin("Error de conexión: ${t.message}")
            }
        })
    }
}