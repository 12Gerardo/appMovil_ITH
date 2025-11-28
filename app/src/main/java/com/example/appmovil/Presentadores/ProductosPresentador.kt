package com.example.appmovil.presentadores

import android.content.Context
import com.example.appmovil.contratos.ContratoProductos
import com.example.appmovil.modelos.Producto
import com.example.appmovil.modelos.RespuestaProductos
import com.example.appmovil.modelos.ProductosModelo
import com.example.appmovil.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ProductosPresentador(
    private val vista: ContratoProductos.Vista,
    private val context: Context
) : ContratoProductos.Presentador {

    private val modeloLocal = ProductosModelo(context)
    private val apiService = RetrofitClient.apiService

    override fun cargarProductos() {
        val call = apiService.obtenerProductos()

        call.enqueue(object : Callback<RespuestaProductos> {
            override fun onResponse(call: Call<RespuestaProductos>, response: Response<RespuestaProductos>) {
                if (response.isSuccessful && response.body()?.success == true) {
                    val productos = response.body()?.data?.productos ?: emptyList()
                    vista.cargarProductos(productos)
                } else {
                    modeloLocal.obtenerProductos { productos ->
                        vista.cargarProductos(productos ?: emptyList())
                    }
                }
            }

            override fun onFailure(call: Call<RespuestaProductos>, t: Throwable) {
                modeloLocal.obtenerProductos { productos ->
                    vista.cargarProductos(productos ?: emptyList())
                }
            }
        })
    }

    override fun agregarAlCarrito(producto: Producto, cantidad: Int) {
        modeloLocal.guardarEnCarrito(producto, cantidad)
        vista.mostrarProductoAgregado(producto)
    }

    override fun cargarProductosPorCategoria(categoriaId: Int) {
        modeloLocal.obtenerProductos { productos ->
            val filtrados = productos?.filter { it.id_categoria == categoriaId } ?: emptyList()
            vista.cargarProductos(filtrados)
        }
    }
}