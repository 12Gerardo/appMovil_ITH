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
import com.example.appmovil.contratos.ContratoGestionCategorias
import com.example.appmovil.modelos.Categoria2
import com.example.appmovil.presentadores.GestionCategoriasPresentador

class GestionCategoriasFragment : Fragment(), ContratoGestionCategorias.Vista {

    private lateinit var presentador: GestionCategoriasPresentador
    private lateinit var tvTotalCategorias: TextView
    private lateinit var tvCategoriasActivas: TextView
    private lateinit var tvTotalProductos: TextView
    private lateinit var btnAgregarCategoria: Button

    override fun mostrarCategoriaEliminado() {
        Toast.makeText(requireContext(), "Categoría eliminada", Toast.LENGTH_SHORT).show()
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_gestion_categorias, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        presentador = GestionCategoriasPresentador(this)

        // Inicializar vistas
        tvTotalCategorias = view.findViewById(R.id.tv_total_categorias)
        tvCategoriasActivas = view.findViewById(R.id.tv_categorias_activas)
        tvTotalProductos = view.findViewById(R.id.tv_total_productos_cat)
        btnAgregarCategoria = view.findViewById(R.id.btn_agregar_categoria)

        // Configurar listeners
        btnAgregarCategoria.setOnClickListener {
            mostrarDialogoAgregarCategoria()
        }

        // Cargar datos
        presentador.cargarCategorias()
        presentador.cargarEstadisticas()
    }

    override fun mostrarCategorias(categoria2s: List<Categoria2>) {
        // Aquí configurarías tu RecyclerView o TableLayout
        // Por ahora solo mostramos un mensaje
        Toast.makeText(requireContext(), "Cargadas ${categoria2s.size} categorías", Toast.LENGTH_SHORT).show()
    }

    override fun mostrarEstadisticas(total: Int, activas: Int, totalProductos: Int) {
        tvTotalCategorias.text = total.toString()
        tvCategoriasActivas.text = activas.toString()
        tvTotalProductos.text = totalProductos.toString()
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(requireContext(), mensaje, Toast.LENGTH_SHORT).show()
    }

    override fun mostrarCategoriaAgregada() {
        Toast.makeText(requireContext(), "Categoría agregada correctamente", Toast.LENGTH_SHORT).show()
    }

    override fun mostrarCategoriaActualizada() {
        Toast.makeText(requireContext(), "Categoría actualizada correctamente", Toast.LENGTH_SHORT).show()
    }

    override fun mostrarCategoriaEliminada() {
        Toast.makeText(requireContext(), "Categoría eliminada correctamente", Toast.LENGTH_SHORT).show()
    }

    private fun mostrarDialogoAgregarCategoria() {
        Toast.makeText(requireContext(), "Funcionalidad: Agregar categoría", Toast.LENGTH_SHORT).show()
    }
}