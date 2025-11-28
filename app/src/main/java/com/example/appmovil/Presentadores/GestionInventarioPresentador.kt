package com.example.appmovil.presentadores

import com.example.appmovil.contratos.ContratoGestionInventario
import com.example.appmovil.modelos.MovimientoInventario
import com.example.appmovil.modelos.Producto
import com.example.appmovil.modelos.RespuestaProductos
import com.example.appmovil.network.RetrofitClient

class GestionInventarioPresentador(
    private val vista: ContratoGestionInventario.Vista
) : ContratoGestionInventario.Presentador {

    private val modelo: ContratoGestionInventario.Modelo = GestionInventarioModelo()

    override fun cargarMovimientos() {
        modelo.obtenerMovimientos { movimientos ->
            if (movimientos != null) {
                vista.mostrarMovimientos(movimientos)
            } else {
                vista.mostrarError("Error al cargar movimientos")
            }
        }
    }

    override fun cargarEstadisticas() {
        modelo.obtenerEstadisticas { stats ->
            if (stats != null) {
                vista.mostrarEstadisticas(
                    totalProductos = stats["totalProductos"] as? Int ?: 0,
                    stockBajo = stats["stockBajo"] as? Int ?: 0,
                    sinStock = stats["sinStock"] as? Int ?: 0,
                    valorTotal = stats["valorTotal"] as? Double ?: 0.0
                )
            }
        }
    }

    override fun registrarMovimiento(productoId: Int, tipo: String, cantidad: Int, motivo: String) {
        modelo.registrarMovimiento(productoId, tipo, cantidad, motivo) { success ->
            if (success) {
                vista.mostrarMovimientoRegistrado()
                cargarMovimientos()
                cargarEstadisticas()
            } else {
                vista.mostrarError("Error al registrar movimiento")
            }
        }
    }

    fun cargarProductos() {
        modelo.obtenerProductos { productos ->
            if (productos != null) {
                vista.mostrarProductosParaMovimiento(productos)
            }
        }
    }

    fun ajustarStock(idProducto: Int, nuevaCantidad: Int, motivo: String) {
        registrarMovimiento(idProducto, "ajuste", nuevaCantidad, motivo)
    }
}

class GestionInventarioModelo : ContratoGestionInventario.Modelo {

    private val apiService = RetrofitClient.apiService

    override fun obtenerProductos(callback: (List<Producto>?) -> Unit) {
        apiService.obtenerProductos().enqueue(object : retrofit2.Callback<RespuestaProductos> {
            override fun onResponse(call: retrofit2.Call<RespuestaProductos>, response: retrofit2.Response<RespuestaProductos>) {
                if (response.isSuccessful && response.body()?.success == true) {
                    val productos = response.body()?.data?.productos
                    callback(productos)
                } else {
                    callback(null)
                }
            }

            override fun onFailure(call: retrofit2.Call<RespuestaProductos>, t: Throwable) {
                callback(null)
            }
        })
    }

    override fun obtenerMovimientos(callback: (List<MovimientoInventario>?) -> Unit) {
        // TEMPORAL: Datos mock
        val movimientos = listOf(
            MovimientoInventario(1, 1, "Café Americano", "entrada", 50, 0, 50, "2024-01-01", "Admin", "Compra"),
            MovimientoInventario(2, 1, "Café Americano", "salida", -1, 50, 49, "2024-01-02", "Vendedor", "Venta")
        )
        callback(movimientos)
    }

    override fun obtenerEstadisticas(callback: (Map<String, Any>?) -> Unit) {
        // TEMPORAL: Datos mock
        val stats = mapOf(
            "totalProductos" to 45,
            "stockBajo" to 5,
            "sinStock" to 2,
            "valorTotal" to 7830.0
        )
        callback(stats)
    }

    override fun registrarMovimiento(productoId: Int, tipo: String, cantidad: Int, motivo: String, callback: (Boolean) -> Unit) {
        // TEMPORAL: Simulación exitosa
        callback(true)
    }
}