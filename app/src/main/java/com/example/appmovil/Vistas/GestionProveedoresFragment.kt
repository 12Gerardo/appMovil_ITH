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
import com.example.appmovil.contratos.ContratoGestionProveedores
import com.example.appmovil.modelos.Proveedor2
import com.example.appmovil.presentadores.GestionProveedoresPresentador

class GestionProveedoresFragment : Fragment(), ContratoGestionProveedores.Vista {

    private lateinit var presentador: GestionProveedoresPresentador
    private lateinit var tvTotalProveedores: TextView
    private lateinit var tvTotalProductosProv: TextView
    private lateinit var btnAgregarProveedor: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_gestion_proveedores, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        presentador = GestionProveedoresPresentador(this)

        // Inicializar vistas
        tvTotalProveedores = view.findViewById(R.id.tv_total_proveedores)
        tvTotalProductosProv = view.findViewById(R.id.tv_total_productos_prov)
        btnAgregarProveedor = view.findViewById(R.id.btn_agregar_proveedor)

        // Configurar listeners
        btnAgregarProveedor.setOnClickListener {
            mostrarDialogoAgregarProveedor()
        }

        // Cargar datos
        presentador.cargarProveedores()
        presentador.cargarEstadisticas()
    }

    override fun mostrarProveedores(proveedores: List<Proveedor2>) {
        Toast.makeText(requireContext(), "Cargados ${proveedores.size} proveedores", Toast.LENGTH_SHORT).show()
    }

    override fun mostrarEstadisticas(total: Int, activos: Int, totalProductos: Int) {
        tvTotalProveedores.text = total.toString()
        // tvProveedoresActivos estaría en otro TextView si lo agregas
        tvTotalProductosProv.text = totalProductos.toString()
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(requireContext(), mensaje, Toast.LENGTH_SHORT).show()
    }

    override fun mostrarProveedorAgregado() {
        Toast.makeText(requireContext(), "Proveedor agregado correctamente", Toast.LENGTH_SHORT).show()
    }

    override fun mostrarProveedorActualizado() {
        Toast.makeText(requireContext(), "Proveedor actualizado correctamente", Toast.LENGTH_SHORT).show()
    }

    override fun mostrarProveedorEliminado() {
        Toast.makeText(requireContext(), "Proveedor eliminado correctamente", Toast.LENGTH_SHORT).show()
    }

    private fun mostrarDialogoAgregarProveedor() {
        Toast.makeText(requireContext(), "Funcionalidad: Agregar proveedor", Toast.LENGTH_SHORT).show()
    }
}