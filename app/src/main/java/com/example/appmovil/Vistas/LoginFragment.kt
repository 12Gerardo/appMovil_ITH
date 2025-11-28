package com.example.appmovil.Vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView // Import necesario
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.appmovil.R
import com.example.appmovil.contratos.ContratoLogin
import com.example.appmovil.modelos.RespuestaLogin
import com.example.appmovil.presentadores.LoginPresentador
import com.example.appmovil.util.SharedPrefManager

class LoginFragment : Fragment(), ContratoLogin.Vista {

    private lateinit var etAlias: EditText
    private lateinit var etContrasena: EditText
    private lateinit var btnLogin: Button
    private lateinit var tvRegistrarse: TextView // Declaración para el botón de registro
    private lateinit var presentador: LoginPresentador

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_login, container, false)

        etAlias = view.findViewById(R.id.et_email_login)
        etContrasena = view.findViewById(R.id.et_password_login)
        btnLogin = view.findViewById(R.id.btn_login)
        tvRegistrarse = view.findViewById(R.id.tv_registrarse) // Inicialización para el botón de registro

        presentador = LoginPresentador(this)

        // 1. Listener para INICIAR SESIÓN (Tu lógica original)
        btnLogin.setOnClickListener {
            val alias = etAlias.text.toString()
            val contrasena = etContrasena.text.toString()

            if (alias.isEmpty() || contrasena.isEmpty()) {
                Toast.makeText(requireContext(), "Por favor completa todos los campos", Toast.LENGTH_SHORT).show()
            } else {
                presentador.login(alias, contrasena)
            }
        }

        // 2. Listener para REGISTRARSE (La corrección principal)
        tvRegistrarse.setOnClickListener {
            // Navega a la acción definida en nav_graph para ir al RegistroFragment
            findNavController().navigate(R.id.action_loginFragment_to_registroFragment)
        }

        return view
    }

    override fun mostrarLoginExitoso(usuario: RespuestaLogin) {
        Toast.makeText(requireContext(), "¡Bienvenido ${usuario.nombre_completo}!", Toast.LENGTH_SHORT).show()

        usuario.id_usuario?.let { userId ->
            SharedPrefManager.saveUserId(requireContext(), userId)
            SharedPrefManager.saveUserInfo(
                requireContext(),
                usuario.nombre_completo ?: "Usuario",
                usuario.email ?: "usuario@ith.edu.mx",
                userId,
                usuario.rol
            )
        }

        try {
            // Utilizamos las acciones de navegación definidas en nav_graph para limpiar la pila
            if (usuario.rol == "admin" || usuario.rol == "administrador") {
                findNavController().navigate(R.id.action_loginFragment_to_dashboardFragment)
            } else {
                findNavController().navigate(R.id.action_loginFragment_to_inicioFragment)
            }
        } catch (e: Exception) {
            Toast.makeText(requireContext(), "Error de navegación: ${e.message}", Toast.LENGTH_SHORT).show()
        }

        etAlias.text.clear()
        etContrasena.text.clear()
    }

    override fun mostrarErrorLogin(mensaje: String) {
        Toast.makeText(requireContext(), mensaje, Toast.LENGTH_SHORT).show()
        etContrasena.text.clear()
    }
}