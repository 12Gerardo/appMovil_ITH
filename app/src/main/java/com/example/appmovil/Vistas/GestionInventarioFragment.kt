package com.example.appmovil.Vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.appmovil.R
import com.example.appmovil.contratos.ContratoGestionInventario
import com.example.appmovil.modelos.MovimientoInventario
import com.example.appmovil.presentadores.GestionInventarioPresentador

class GestionInventarioFragment : Fragment(), ContratoGestionInventario.Vista {

    private lateinit var presentador: GestionInventarioPresentador
    private lateinit var tvTotalProductosInv: TextView
    private lateinit var tvStockBajoInv: TextView
    private lateinit var tvSinStockInv: TextView
    private lateinit var tvValorTotal: TextView
    private lateinit var btnNuevoMovimiento: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_gestion_inventario, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        presentador = GestionInventarioPresentador(this)

        // Inicializar vistas
        tvTotalProductosInv = view.findViewById(R.id.tv_total_productos_inv)
        tvStockBajoInv = view.findViewById(R.id.tv_stock_bajo_inv)
        tvSinStockInv = view.findViewById(R.id.tv_sin_stock_inv)
        tvValorTotal = view.findViewById(R.id.tv_valor_total)
        btnNuevoMovimiento = view.findViewById(R.id.btn_nuevo_movimiento)

        // Configurar listeners
        btnNuevoMovimiento.setOnClickListener {
            mostrarDialogoNuevoMovimiento()
        }

        // Cargar datos
        presentador.cargarMovimientos()
        presentador.cargarEstadisticas()
    }

    override fun mostrarMovimientos(movimientos: List<MovimientoInventario>) {
        Toast.makeText(requireContext(), "Cargados ${movimientos.size} movimientos", Toast.LENGTH_SHORT).show()
    }

    override fun mostrarEstadisticas(totalProductos: Int, stockBajo: Int, sinStock: Int, valorTotal: Double) {
        tvTotalProductosInv.text = totalProductos.toString()
        tvStockBajoInv.text = stockBajo.toString()
        tvSinStockInv.text = sinStock.toString()
        tvValorTotal.text = "$${"%.2f".format(valorTotal)}"
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(requireContext(), mensaje, Toast.LENGTH_SHORT).show()
    }

    override fun mostrarMovimientoRegistrado() {
        Toast.makeText(requireContext(), "Movimiento registrado correctamente", Toast.LENGTH_SHORT).show()
    }

    override fun mostrarProductosParaMovimiento(productos: List<com.example.appmovil.modelos.Producto>) {
        // Para diálogo de selección de productos
    }

    private fun mostrarDialogoNuevoMovimiento() {
        Toast.makeText(requireContext(), "Funcionalidad: Nuevo movimiento", Toast.LENGTH_SHORT).show()
    }
}