package com.example.appmovil.modelos

import com.example.appmovil.contratos.ContratoGestionProductos
<<<<<<< HEAD
import com.example.appmovil.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class GestionProductosModelo : ContratoGestionProductos.Modelo {

    private val apiService = RetrofitClient.apiService

    // ===========================================
    // FUNCIONES DE LECTURA (R)
    // ===========================================

    // ✅ OBTENER PRODUCTOS REALES DESDE LA API
    override fun obtenerProductos(callback: (List<Producto>?) -> Unit) {
        val call = apiService.obtenerProductos()

        call.enqueue(object : Callback<RespuestaProductos> {
            override fun onResponse(call: Call<RespuestaProductos>, response: Response<RespuestaProductos>) {
                if (response.isSuccessful && response.body()?.success == true) {
                    val lista = response.body()?.data?.productos ?: emptyList()
                    callback(lista)
                } else {
                    // Log o manejo de error si el cuerpo no indica éxito
                    callback(emptyList())
                }
            }

            override fun onFailure(call: Call<RespuestaProductos>, t: Throwable) {
                // Error de red/conexión
                callback(emptyList())
            }
        })
    }

    // ✅ CALCULAR ESTADÍSTICAS REALES
    override fun obtenerEstadisticas(callback: (Map<String, Int>?) -> Unit) {
        obtenerProductos { productos ->
            if (productos != null) {
                val total = productos.size
                // Contamos activos (estado 1)
                val activos = productos.count { it.estado == 1 }
                // Contamos stock bajo (menos de 10)
                val stockBajo = productos.count { (it.stock ?: 0) < 10 && (it.stock ?: 0) > 0 } // Solo si > 0
                // Contamos sin stock (0)
                val sinStock = productos.count { (it.stock ?: 0) == 0 }

                val stats = mapOf(
                    "total" to total,
                    "activos" to activos,
                    "stockBajo" to stockBajo,
                    "sinStock" to sinStock
                )
                callback(stats)
            } else {
                callback(null)
            }
        }
    }

    // ===========================================
    // FUNCIONES CRUD (C, U, D) - IMPLEMENTACIÓN
    // ===========================================

    // 1. CREAR PRODUCTO (CREATE)
    override fun guardarProducto(producto: Producto, callback: (Boolean) -> Unit) {
        // La API espera: nombre, descripcion, precio, stock, categoria, imagen
        val call = apiService.crearProducto(
            nombre = producto.nombre,
            descripcion = producto.descripcion ?: "",
            precio = producto.precio_venta,
            stock = producto.stock ?: 0,
            categoria = producto.id_categoria,
            imagen = producto.Imagen ?: ""
        )
        call.enqueue(createSimpleCallback(callback))
    }

    // 2. ACTUALIZAR PRODUCTO (UPDATE)
    override fun actualizarProducto(producto: Producto, callback: (Boolean) -> Unit) {
        // La API espera: id_producto, nombre, descripcion, precio, stock, categoria, imagen, estado
        val call = apiService.editarProducto(
            id = producto.id_producto,
            nombre = producto.nombre,
            descripcion = producto.descripcion ?: "",
            precio = producto.precio_venta,
            stock = producto.stock ?: 0,
            categoria = producto.id_categoria,
            imagen = producto.Imagen ?: "",
            estado = producto.estado ?: 1 // Asumimos 1 si no está definido
        )
        call.enqueue(createSimpleCallback(callback))
    }

    // 3. ELIMINAR PRODUCTO (DELETE - Eliminación Lógica)
    override fun eliminarProducto(idProducto: Int, callback: (Boolean) -> Unit) {
        val call = apiService.eliminarProducto(idProducto)
        call.enqueue(createSimpleCallback(callback))
    }

    // Función auxiliar para manejar la respuesta simple de éxito/fracaso
    private fun createSimpleCallback(callback: (Boolean) -> Unit): Callback<RespuestaRegistro> {
        return object : Callback<RespuestaRegistro> {
            override fun onResponse(call: Call<RespuestaRegistro>, response: Response<RespuestaRegistro>) {
                // Si la respuesta HTTP es 200 y el cuerpo JSON indica éxito
                val success = response.isSuccessful && response.body()?.success == true
                callback(success)
            }

            override fun onFailure(call: Call<RespuestaRegistro>, t: Throwable) {
                // Error de red (sin internet, timeout, etc.)
                callback(false)
            }
        }
=======


class GestionProductosModelo : ContratoGestionProductos.Modelo {
    override fun obtenerProductos(callback: (List<Producto>?) -> Unit) {
        // Datos de ejemplo
        val productos = listOf(
            Producto(1, "Café Americano", "Café negro", 25.0, 50, null, "si", 1, "Bebidas"),
            Producto(2, "Sandwich Jamón", "Sandwich de jamón y queso", 35.0, 20, null, "si", 2, "Comidas")
        )
        callback(productos)
    }

    override fun obtenerEstadisticas(callback: (Map<String, Int>?) -> Unit) {
        val stats = mapOf(
            "total" to 45,
            "activos" to 40,
            "stockBajo" to 5,
            "sinStock" to 2
        )
        callback(stats)
    }

    override fun guardarProducto(producto: Producto, callback: (Boolean) -> Unit) {
        // Simular guardado
        callback(true)
    }

    override fun actualizarProducto(producto: Producto, callback: (Boolean) -> Unit) {
        // Simular actualización
        callback(true)
    }

    override fun eliminarProducto(idProducto: Int, callback: (Boolean) -> Unit) {
        // Simular eliminación
        callback(true)
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
    }
}