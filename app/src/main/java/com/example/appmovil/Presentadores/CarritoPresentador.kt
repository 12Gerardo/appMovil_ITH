package com.example.appmovil.presentadores

import android.content.Context
import com.example.appmovil.contratos.ContratoCarrito
import com.example.appmovil.modelos.CarritoModelo
import com.google.gson.Gson

class CarritoPresentador(
    private val vista: ContratoCarrito.Vista,
    private val context: Context
) : ContratoCarrito.Presentador {

    private val modelo: ContratoCarrito.Modelo = CarritoModelo(context)
    private val gson = Gson()

    override fun cargarCarrito() {
        val list = modelo.obtenerCarrito()
        vista.cargarCarrito(list)
        calcularTotal()
    }

    override fun actualizarCantidad(productoId: Int, nuevaCantidad: Int) {
        modelo.actualizarProductoCarrito(productoId, nuevaCantidad)
        cargarCarrito()
        vista.mostrarMensaje("Cantidad actualizada")
    }

    override fun eliminarProducto(productoId: Int) {
        modelo.eliminarProductoCarrito(productoId)
        cargarCarrito()
        vista.mostrarMensaje("Producto eliminado")
    }

    override fun calcularTotal() {
        val list = modelo.obtenerCarrito()
        val total = list.sumOf { it.subtotal }
        vista.actualizarTotal(total)
    }

    override fun realizarPedido() {
        val productos = modelo.obtenerCarrito()

        if (productos.isEmpty()) {
            vista.mostrarMensaje("El carrito está vacío")
            return
        }

        // Por ahora solo limpiamos el carrito (simulación)
        modelo.limpiarCarrito()
        vista.cargarCarrito(emptyList())
        vista.actualizarTotal(0.0)
        vista.mostrarMensaje("Pedido realizado correctamente")
    }
}