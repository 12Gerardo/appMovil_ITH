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
import com.example.appmovil.contratos.ContratoGestionUsuarios
import com.example.appmovil.modelos.Usuario
import com.example.appmovil.presentadores.GestionUsuariosPresentador

class GestionUsuariosFragment : Fragment(), ContratoGestionUsuarios.Vista {

    private lateinit var presentador: GestionUsuariosPresentador
    private lateinit var tvTotalUsuarios: TextView
    private lateinit var tvUsuariosActivos: TextView
    private lateinit var tvAdministradores: TextView
    private lateinit var tvUsuariosInactivos: TextView
    private lateinit var btnAgregarUsuario: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_gestion_usuarios, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        presentador = GestionUsuariosPresentador(this)

        // Inicializar vistas
        tvTotalUsuarios = view.findViewById(R.id.tv_total_usuarios)
        tvUsuariosActivos = view.findViewById(R.id.tv_usuarios_activos)
        tvAdministradores = view.findViewById(R.id.tv_administradores)
        tvUsuariosInactivos = view.findViewById(R.id.tv_usuarios_inactivos)
        btnAgregarUsuario = view.findViewById(R.id.btn_agregar_usuario)

        // Configurar listeners
        btnAgregarUsuario.setOnClickListener {
            mostrarDialogoAgregarUsuario()
        }

        // Cargar datos
        presentador.cargarUsuarios()
        presentador.cargarEstadisticas()
    }

    override fun mostrarUsuarios(usuarios: List<Usuario>) {
        Toast.makeText(requireContext(), "Cargados ${usuarios.size} usuarios", Toast.LENGTH_SHORT).show()
    }

    override fun mostrarEstadisticas(total: Int, activos: Int, administradores: Int, inactivos: Int) {
        tvTotalUsuarios.text = total.toString()
        tvUsuariosActivos.text = activos.toString()
        tvAdministradores.text = administradores.toString()
        tvUsuariosInactivos.text = inactivos.toString()
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(requireContext(), mensaje, Toast.LENGTH_SHORT).show()
    }

    override fun mostrarUsuarioAgregado() {
        Toast.makeText(requireContext(), "Usuario agregado correctamente", Toast.LENGTH_SHORT).show()
    }

    override fun mostrarUsuarioActualizado() {
        Toast.makeText(requireContext(), "Usuario actualizado correctamente", Toast.LENGTH_SHORT).show()
    }

    override fun mostrarUsuarioEliminado() {
        Toast.makeText(requireContext(), "Usuario eliminado correctamente", Toast.LENGTH_SHORT).show()
    }

    private fun mostrarDialogoAgregarUsuario() {
        Toast.makeText(requireContext(), "Funcionalidad: Agregar usuario", Toast.LENGTH_SHORT).show()
    }
}