package com.example.appmovil.Vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.appmovil.R
import com.example.appmovil.contratos.ContratoCarrito
import com.example.appmovil.modelos.ProductoCarrito
import com.example.appmovil.presentadores.CarritoPresentador

class CarritoFragment : Fragment(), ContratoCarrito.Vista {

    private lateinit var presentador: CarritoPresentador
    private lateinit var recycler: RecyclerView
    private lateinit var adapter: CarritoAdapter

    // Vistas
    private lateinit var tvTotal: TextView
    private lateinit var tvSubtotal: TextView
    private lateinit var tvServicio: TextView
    private lateinit var btnConfirmar: Button
    private lateinit var txtTituloProductos: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Asegúrate de que este layout exista
        return inflater.inflate(R.layout.fragment_carrito, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Vincular vistas con los IDs del XML nuevo
        recycler = view.findViewById(R.id.recycler_carrito)
        tvTotal = view.findViewById(R.id.txt_total)
        tvSubtotal = view.findViewById(R.id.txt_subtotal)
        tvServicio = view.findViewById(R.id.txt_servicio)
        btnConfirmar = view.findViewById(R.id.btn_confirmar_pedido)
        txtTituloProductos = view.findViewById(R.id.txt_titulo_productos)

        // 2. Configurar RecyclerView
        recycler.layoutManager = LinearLayoutManager(requireContext())

        // 3. Inicializar Presentador
        presentador = CarritoPresentador(this, requireContext())

        // 4. Configurar Adapter
        adapter = CarritoAdapter(
            items = emptyList(), // Inicia vacío, luego se llena
            onMasClick = { item ->
                presentador.actualizarCantidad(item.id_producto, item.cantidad + 1)
            },
            onMenosClick = { item ->
                if (item.cantidad > 1) {
                    presentador.actualizarCantidad(item.id_producto, item.cantidad - 1)
                } else {
                    presentador.eliminarProducto(item.id_producto)
                }
            },
            onEliminarClick = { item ->
                presentador.eliminarProducto(item.id_producto)
            }
        )
        recycler.adapter = adapter

        // 5. Botón Confirmar
        btnConfirmar.setOnClickListener {
            presentador.realizarPedido()
        }

        // 6. Cargar datos
        presentador.cargarCarrito()
    }

    // --- IMPLEMENTACIÓN DEL CONTRATO (Solución de Errores) ---

    // ✅ Soluciona: 'mostrarCarrito' overrides nothing
    override fun mostrarCarrito(productos: List<ProductoCarrito>) {
        adapter.actualizarCarrito(productos) // El adapter debe tener este método 'actualizarCarrito'

        if (productos.isEmpty()) {
            txtTituloProductos.text = "📦 Carrito vacío"
            btnConfirmar.isEnabled = false
            btnConfirmar.alpha = 0.5f
        } else {
            txtTituloProductos.text = "📦 Productos (${productos.size})"
            btnConfirmar.isEnabled = true
            btnConfirmar.alpha = 1.0f
        }
    }

    // ✅ Soluciona: 'actualizarTotal' error
    override fun actualizarTotal(total: Double) {
        val subtotal = total
        val servicio = total * 0.10 // 10%
        val granTotal = subtotal + servicio

        tvSubtotal.text = "$${"%.2f".format(subtotal)}"
        tvServicio.text = "$${"%.2f".format(servicio)}"
        tvTotal.text = "$${"%.2f".format(granTotal)}"
    }

    // ✅ Soluciona: 'mostrarError' overrides nothing
    override fun mostrarError(mensaje: String) {
        Toast.makeText(context, "❌ $mensaje", Toast.LENGTH_SHORT).show()
    }

    // ✅ Soluciona: 'mostrarMensaje' is not implemented
    override fun mostrarMensaje(mensaje: String) {
        Toast.makeText(context, "ℹ️ $mensaje", Toast.LENGTH_SHORT).show()
    }

    // ✅ Soluciona: 'mostrarPedidoRealizado' overrides nothing
    override fun mostrarPedidoRealizado() {
        Toast.makeText(context, "✅ ¡Pedido enviado con éxito!", Toast.LENGTH_LONG).show()
        presentador.cargarCarrito() // Refrescar para vaciar
    }
}