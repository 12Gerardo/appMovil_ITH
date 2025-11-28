package com.example.appmovil.presentadores

import android.content.Context
import com.example.appmovil.contratos.ContratoProductos
import com.example.appmovil.modelos.Producto
import com.example.appmovil.modelos.RespuestaProductos
import com.example.appmovil.util.SharedPrefManager // Asegúrate de importar esto
import com.example.appmovil.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ProductosPresentador(
    private val vista: ContratoProductos.Vista,
    private val context: Context
) : ContratoProductos.Presentador {

    private val apiService = RetrofitClient.apiService

    // ✅ ESTA FUNCIÓN AHORA ACEPTA categoriaId
    override fun cargarProductos(categoriaId: Int) {
        val call = apiService.obtenerProductos()

        call.enqueue(object : Callback<RespuestaProductos> {
            override fun onResponse(call: Call<RespuestaProductos>, response: Response<RespuestaProductos>) {
                if (response.isSuccessful && response.body()?.success == true) {
                    val todos = response.body()?.data?.productos ?: emptyList()

                    // FILTRAR POR CATEGORÍA
                    val filtrados = if (categoriaId > 0) {
                        todos.filter { it.id_categoria == categoriaId }
                    } else {
                        todos
                    }
                    vista.cargarProductos(filtrados)
                } else {
                    vista.mostrarError("No se pudieron cargar productos")
                }
            }

            override fun onFailure(call: Call<RespuestaProductos>, t: Throwable) {
                vista.mostrarError("Error de conexión: ${t.message}")
            }
        })
    }

    // ✅ ESTA FUNCIÓN AGREGA AL CARRITO
    override fun agregarAlCarrito(producto: Producto, cantidad: Int) {
        SharedPrefManager.addToCart(context, producto, cantidad)
        vista.mostrarProductoAgregado(producto)
    }
}