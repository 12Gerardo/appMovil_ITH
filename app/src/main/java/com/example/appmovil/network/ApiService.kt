package com.example.appmovil.network

import com.example.appmovil.modelos.*
import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

<<<<<<< HEAD
    // ==========================================
    // ZONA DE AUTENTICACIÓN Y REGISTRO (Actualizado)
    // ==========================================
    @FormUrlEncoded
    @POST("login.php")
    fun login(@Field("alias") alias: String, @Field("contrasena") contrasena: String): Call<RespuestaLogin>

    // ✅ FUNCIÓN FALTANTE: OBTENER LISTA DE CARRERAS
    @GET("obtener_carreras.php")
    fun obtenerCarreras(): Call<RespuestaCarreras>

    // ✅ FUNCIÓN FALTANTE: REGISTRAR USUARIO
    @FormUrlEncoded
    @POST("registro_usuario.php")
    fun registrarUsuario(
        @Field("nombre") nombre: String,
        @Field("paterno") paterno: String,
        @Field("materno") materno: String,
        @Field("matricula") matricula: String,
        @Field("id_carrera") idCarrera: Int,
        @Field("alias") alias: String,
        @Field("email") email: String,
        @Field("telefono") telefono: String,
        @Field("contrasena") contrasena: String
    ): Call<RespuestaLogin>

    // ==========================================
    // ZONA DE PRODUCTOS Y DASHBOARD (Correcto)
    // ==========================================
    @GET("obtener_productos.php")
    fun obtenerProductos(): Call<RespuestaProductos>

    @GET("dashboard_estadisticas.php")
    fun obtenerEstadisticasDashboard(): Call<RespuestaDashboard>

    // 1. CREAR PRODUCTO
    @FormUrlEncoded
    @POST("crear_producto.php")
    fun crearProducto(
        @Field("nombre") nombre: String,
        @Field("descripcion") descripcion: String,
        @Field("precio") precio: Double,
        @Field("stock") stock: Int,
        @Field("categoria") categoria: Int,
        @Field("imagen") imagen: String
    ): Call<RespuestaRegistro>

    // 2. EDITAR PRODUCTO
    @FormUrlEncoded
    @POST("editar_producto.php")
    fun editarProducto(
        @Field("id_producto") id: Int,
        @Field("nombre") nombre: String,
        @Field("descripcion") descripcion: String,
        @Field("precio") precio: Double,
        @Field("stock") stock: Int,
        @Field("categoria") categoria: Int,
        @Field("imagen") imagen: String,
        @Field("estado") estado: Int
    ): Call<RespuestaRegistro>

    // 3. ELIMINAR PRODUCTO
    @FormUrlEncoded
    @POST("eliminar_producto.php")
    fun eliminarProducto(
        @Field("id_producto") id: Int
    ): Call<RespuestaRegistro>
}
=======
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
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
