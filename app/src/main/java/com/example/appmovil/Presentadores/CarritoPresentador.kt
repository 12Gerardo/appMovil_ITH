package com.example.appmovil.presentadores

import android.content.Context
import com.example.appmovil.contratos.ContratoCarrito
import com.example.appmovil.modelos.CarritoModelo

class CarritoPresentador(
    private val vista: ContratoCarrito.Vista,
    private val context: Context
) : ContratoCarrito.Presentador {

    private val modelo: ContratoCarrito.Modelo = CarritoModelo(context)

    override fun cargarCarrito() {
        // 1. Obtenemos datos del modelo
        val listaProductos = modelo.obtenerCarrito()

        // 2. Se los mandamos a la vista (¡OJO: Es mostrarCarrito, no cargarCarrito!)
        vista.mostrarCarrito(listaProductos)

        // 3. Calculamos el total y actualizamos la vista
        calcularTotal()
    }

    override fun actualizarCantidad(productoId: Int, nuevaCantidad: Int) {
        modelo.actualizarProductoCarrito(productoId, nuevaCantidad)
        // Recargamos para ver los cambios de precio/cantidad
        cargarCarrito()
    }

    override fun eliminarProducto(productoId: Int) {
        modelo.eliminarProductoCarrito(productoId)
        cargarCarrito()
        vista.mostrarMensaje("Producto eliminado")
    }

    override fun realizarPedido() {
        val productos = modelo.obtenerCarrito()

        if (productos.isEmpty()) {
            vista.mostrarError("El carrito está vacío")
            return
        }

        // Aquí iría tu lógica de enviar a BD (API)
        // Por ahora simulamos éxito:

        modelo.limpiarCarrito() // Borramos datos
        vista.mostrarPedidoRealizado() // Avisamos a la vista
    }

    // ❌ QUITE EL 'override' PORQUE ESTO ES INTERNO, NO DEL CONTRATO
    private fun calcularTotal() {
        val lista = modelo.obtenerCarrito()
        val total = lista.sumOf { it.subtotal }
        vista.actualizarTotal(total)
    }
}