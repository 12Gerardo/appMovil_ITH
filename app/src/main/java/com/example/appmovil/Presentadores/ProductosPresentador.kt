package com.example.appmovil.presentadores

import android.content.Context
import com.example.appmovil.contratos.ContratoProductos
import com.example.appmovil.modelos.Producto
import com.example.appmovil.modelos.RespuestaProductos
<<<<<<< HEAD
import com.example.appmovil.util.SharedPrefManager // Asegúrate de importar esto
=======
import com.example.appmovil.modelos.ProductosModelo
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
import com.example.appmovil.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ProductosPresentador(
    private val vista: ContratoProductos.Vista,
    private val context: Context
) : ContratoProductos.Presentador {

<<<<<<< HEAD
    private val apiService = RetrofitClient.apiService

    // ✅ ESTA FUNCIÓN AHORA ACEPTA categoriaId
    override fun cargarProductos(categoriaId: Int) {
=======
    private val modeloLocal = ProductosModelo(context)
    private val apiService = RetrofitClient.apiService

    override fun cargarProductos() {
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
        val call = apiService.obtenerProductos()

        call.enqueue(object : Callback<RespuestaProductos> {
            override fun onResponse(call: Call<RespuestaProductos>, response: Response<RespuestaProductos>) {
                if (response.isSuccessful && response.body()?.success == true) {
<<<<<<< HEAD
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
=======
                    val productos = response.body()?.data?.productos ?: emptyList()
                    vista.cargarProductos(productos)
                } else {
                    modeloLocal.obtenerProductos { productos ->
                        vista.cargarProductos(productos ?: emptyList())
                    }
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
                }
            }

            override fun onFailure(call: Call<RespuestaProductos>, t: Throwable) {
<<<<<<< HEAD
                vista.mostrarError("Error de conexión: ${t.message}")
=======
                modeloLocal.obtenerProductos { productos ->
                    vista.cargarProductos(productos ?: emptyList())
                }
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
            }
        })
    }

<<<<<<< HEAD
    // ✅ ESTA FUNCIÓN AGREGA AL CARRITO
    override fun agregarAlCarrito(producto: Producto, cantidad: Int) {
        SharedPrefManager.addToCart(context, producto, cantidad)
        vista.mostrarProductoAgregado(producto)
    }
=======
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
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
}