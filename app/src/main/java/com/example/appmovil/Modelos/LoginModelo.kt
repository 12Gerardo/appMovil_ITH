package com.example.appmovil.modelos

import com.example.appmovil.contratos.ContratoLogin
import com.example.appmovil.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginModelo : ContratoLogin.Modelo {
    private val apiService = RetrofitClient.apiService

    override fun loginUsuario(alias: String, contrasena: String, callback: (RespuestaLogin?) -> Unit) {
        apiService.login(alias, contrasena).enqueue(object : Callback<RespuestaLogin> {
            override fun onResponse(call: Call<RespuestaLogin>, response: Response<RespuestaLogin>) {
                if (response.isSuccessful) {
                    callback(response.body())
                } else {
                    callback(null)
                }
            }

            override fun onFailure(call: Call<RespuestaLogin>, t: Throwable) {
                callback(null)
            }
        })
    }
}