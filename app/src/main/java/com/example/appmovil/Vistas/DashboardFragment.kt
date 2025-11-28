package com.example.appmovil.Vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.cardview.widget.CardView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.appmovil.R
import com.example.appmovil.contratos.ContratoDashboard
import com.example.appmovil.modelos.Estadisticas
import com.example.appmovil.presentadores.DashboardPresentador

class DashboardFragment : Fragment(), ContratoDashboard.Vista {

    private lateinit var presentador: DashboardPresentador

    // Solo mantener los TextViews que EXISTEN en tu layout
    private lateinit var tvTotalProductos: TextView
    private lateinit var tvProductosActivos: TextView
    private lateinit var tvStockBajo: TextView
    private lateinit var tvSinStock: TextView
    private lateinit var tvTotalCategorias: TextView
    private lateinit var tvCategoriasActivas: TextView
    private lateinit var tvTotalProveedores: TextView
    private lateinit var tvTotalUsuarios: TextView
    private lateinit var tvUsuariosActivos: TextView
    private lateinit var tvAdministradores: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_dashboard, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        presentador = DashboardPresentador(this)

        inicializarVistas(view)
        configurarCards(view)
        presentador.cargarEstadisticas()
    }

    private fun inicializarVistas(view: View) {
        // Solo inicializar los TextViews que realmente existen
        try {
            tvTotalProductos = view.findViewById(R.id.tv_total_productos)
            tvProductosActivos = view.findViewById(R.id.tv_productos_activos)
            tvStockBajo = view.findViewById(R.id.tv_stock_bajo)
            tvSinStock = view.findViewById(R.id.tv_sin_stock)
            tvTotalCategorias = view.findViewById(R.id.tv_total_categorias)
            tvCategoriasActivas = view.findViewById(R.id.tv_categorias_activas)
            tvTotalProveedores = view.findViewById(R.id.tv_total_proveedores)
            tvTotalUsuarios = view.findViewById(R.id.tv_total_usuarios)
            tvUsuariosActivos = view.findViewById(R.id.tv_usuarios_activos)
            tvAdministradores = view.findViewById(R.id.tv_administradores)
        } catch (e: Exception) {
            // Si algún TextView no existe, no pasa nada
        }
    }

    private fun configurarCards(view: View) {
        view.findViewById<CardView>(R.id.card_productos).setOnClickListener {
            findNavController().navigate(R.id.gestionProductosFragment)
        }

        view.findViewById<CardView>(R.id.card_categorias).setOnClickListener {
            findNavController().navigate(R.id.gestionCategoriasFragment)
        }

        view.findViewById<CardView>(R.id.card_proveedores).setOnClickListener {
            findNavController().navigate(R.id.gestionProveedoresFragment)
        }

        view.findViewById<CardView>(R.id.card_inventario).setOnClickListener {
            findNavController().navigate(R.id.gestionInventarioFragment)
        }

        view.findViewById<CardView>(R.id.card_usuarios).setOnClickListener {
            findNavController().navigate(R.id.gestionUsuariosFragment)
        }

        view.findViewById<CardView>(R.id.card_ventas).setOnClickListener {
            Toast.makeText(requireContext(), "Módulo de Ventas - Próximamente", Toast.LENGTH_SHORT).show()
        }

        view.findViewById<CardView>(R.id.card_reportes).setOnClickListener {
            Toast.makeText(requireContext(), "Módulo de Reportes - Próximamente", Toast.LENGTH_SHORT).show()
        }
    }

    override fun mostrarEstadisticas(estadisticas: Estadisticas) {
        // Solo actualizar los TextViews que existen
        try {
            tvTotalProductos.text = estadisticas.totalProductos.toString()
            tvProductosActivos.text = estadisticas.productosActivos.toString()
            tvStockBajo.text = estadisticas.stockBajo.toString()
            tvSinStock.text = estadisticas.sinStock.toString()
            tvTotalCategorias.text = estadisticas.totalCategorias.toString()
            tvCategoriasActivas.text = estadisticas.categoriasActivas.toString()
            tvTotalProveedores.text = estadisticas.totalProveedores.toString()
            tvTotalUsuarios.text = estadisticas.totalUsuarios.toString()
            tvUsuariosActivos.text = estadisticas.usuariosActivos.toString()
            tvAdministradores.text = estadisticas.administradores.toString()
        } catch (e: Exception) {
            // Si algún TextView no existe, no pasa nada
        }
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(requireContext(), mensaje, Toast.LENGTH_SHORT).show()
    }

    override fun navegarAGestionProductos() {}
    override fun navegarAGestionCategorias() {}
    override fun navegarAGestionProveedores() {}
    override fun navegarAGestionInventario() {}
    override fun navegarAGestionUsuarios() {}
}