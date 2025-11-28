package com.example.appmovil.network

import com.example.appmovil.modelos.*
import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    // ✅ ENDPOINTS EXISTENTES (ya funcionan)
    @FormUrlEncoded
    @POST("login.php")
    fun login(
        @Field("alias") alias: String,
        @Field("contrasena") contrasena: String
    ): Call<RespuestaLogin>

    @GET("productos.php")
    fun obtenerProductos(): Call<RespuestaProductos>

    @FormUrlEncoded
    @POST("registro_pedido.php")
    fun registrarPedido(
        @Field("id_usuario") idUsuario: Int,
        @Field("productos") productos: String,
        @Field("total") total: Double,
        @Field("metodo_pago") metodoPago: String,
        @Field("tipo_entrega") tipoEntrega: String
    ): Call<RespuestaRegistro>

    // ✅ NUEVOS ENDPOINTS (mismo estilo)
    @GET("categorias.php")
    fun obtenerCategorias(): Call<RespuestaCategorias>

    @GET("proveedores.php")
    fun obtenerProveedores(): Call<RespuestaProveedores>

    @GET("dashboard_estadisticas.php")
    fun obtenerEstadisticasDashboard(): Call<RespuestaDashboard>

}
