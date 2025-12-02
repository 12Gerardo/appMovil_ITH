package com.example.appmovil.presentadores

<<<<<<< HEAD
import android.content.Context
import com.example.appmovil.contratos.ContratoLogin
import com.example.appmovil.modelos.RespuestaLogin
=======
import com.example.appmovil.contratos.ContratoLogin
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
import com.example.appmovil.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

<<<<<<< HEAD
// ✅ MODIFICADO: Constructor ahora acepta (vista, context)
class LoginPresentador(
    private val vista: ContratoLogin.Vista,
    private val context: Context
) : ContratoLogin.Presentador {

    private val apiService = RetrofitClient.apiService

    // ✅ MODIFICADO: Renombrado a realizarLogin
    override fun realizarLogin(alias: String, pass: String) {
        if (alias.isEmpty() || pass.isEmpty()) {
=======
class LoginPresentador(private val vista: ContratoLogin.Vista) : ContratoLogin.Presentador {

    private val apiService = RetrofitClient.apiService // ✅ NUEVO

    override fun login(alias: String, contrasena: String) {
        if (alias.isEmpty() || contrasena.isEmpty()) {
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
            vista.mostrarErrorLogin("Por favor completa todos los campos")
            return
        }

<<<<<<< HEAD
        val call = apiService.login(alias, pass)

        call.enqueue(object : Callback<RespuestaLogin> {
            override fun onResponse(call: Call<RespuestaLogin>, response: Response<RespuestaLogin>) {
=======
        // ✅ USAR API REAL
        val call = apiService.login(alias, contrasena)

        call.enqueue(object : Callback<com.example.appmovil.modelos.RespuestaLogin> {
            override fun onResponse(call: Call<com.example.appmovil.modelos.RespuestaLogin>, response: Response<com.example.appmovil.modelos.RespuestaLogin>) {
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
                if (response.isSuccessful && response.body() != null) {
                    val respuesta = response.body()!!
                    if (respuesta.success) {
                        vista.mostrarLoginExitoso(respuesta)
                    } else {
                        vista.mostrarErrorLogin(respuesta.message ?: "Error en el login")
                    }
                } else {
<<<<<<< HEAD
                    vista.mostrarErrorLogin("Error en el servidor: ${response.code()}")
                }
            }

            override fun onFailure(call: Call<RespuestaLogin>, t: Throwable) {
=======
                    vista.mostrarErrorLogin("Error en el servidor")
                }
            }

            override fun onFailure(call: Call<com.example.appmovil.modelos.RespuestaLogin>, t: Throwable) {
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
                vista.mostrarErrorLogin("Error de conexión: ${t.message}")
            }
        })
    }
}