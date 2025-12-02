package com.example.appmovil.Vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
<<<<<<< HEAD
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.appmovil.MainActivity
=======
import android.widget.TextView // Import necesario
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
import com.example.appmovil.R
import com.example.appmovil.contratos.ContratoLogin
import com.example.appmovil.modelos.RespuestaLogin
import com.example.appmovil.presentadores.LoginPresentador
import com.example.appmovil.util.SharedPrefManager

<<<<<<< HEAD
// Importamos los fragments de destino
import com.example.appmovil.Vistas.DashboardFragment
import com.example.appmovil.Vistas.InicioFragment

=======
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
class LoginFragment : Fragment(), ContratoLogin.Vista {

    private lateinit var etAlias: EditText
    private lateinit var etContrasena: EditText
    private lateinit var btnLogin: Button
<<<<<<< HEAD
    private lateinit var tvRegistrarse: TextView
=======
    private lateinit var tvRegistrarse: TextView // Declaración para el botón de registro
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
    private lateinit var presentador: LoginPresentador

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_login, container, false)

        etAlias = view.findViewById(R.id.et_email_login)
        etContrasena = view.findViewById(R.id.et_password_login)
        btnLogin = view.findViewById(R.id.btn_login)
<<<<<<< HEAD
        tvRegistrarse = view.findViewById(R.id.tv_registrarse_login)

        presentador = LoginPresentador(this, requireContext())

        btnLogin.setOnClickListener {
            val alias = etAlias.text.toString().trim()
            val pass = etContrasena.text.toString().trim()
            presentador.realizarLogin(alias, pass)
        }

        tvRegistrarse.setOnClickListener {
            irARegistro()
=======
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
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
        }

        return view
    }

<<<<<<< HEAD
    override fun mostrarLoginExitoso(respuesta: RespuestaLogin) {
        val datosUsuario = respuesta.data

        if (datosUsuario != null) {
            // 1. Guardar sesión
            SharedPrefManager.saveUser(requireContext(), datosUsuario)

            Toast.makeText(requireContext(), "¡Hola ${datosUsuario.nombre_completo}!", Toast.LENGTH_SHORT).show()

            val mainActivity = activity as? MainActivity

            if (mainActivity != null) {
                // ✅ AQUÍ ESTÁ EL CAMBIO: Llamamos a la función que reconstruye el menú
                mainActivity.recargarMenuLateral()

                // 3. Redirección
                val esAdmin = datosUsuario.rol == "2" || datosUsuario.rol.equals("admin", ignoreCase = true)

                if (esAdmin) {
                    mainActivity.cambiarPantalla(DashboardFragment(), R.id.nav_dashboard)
                } else {
                    mainActivity.cambiarPantalla(InicioFragment(), R.id.nav_inicio)
                }
            }
            // ... (limpiar campos, etc)
        }
=======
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
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
    }

    override fun mostrarErrorLogin(mensaje: String) {
        Toast.makeText(requireContext(), mensaje, Toast.LENGTH_SHORT).show()
<<<<<<< HEAD
    }

    override fun irAPantallaPrincipal() {
        (activity as? MainActivity)?.cambiarPantalla(InicioFragment(), R.id.nav_inicio)
    }

    override fun irARegistro() {
        (activity as? MainActivity)?.cambiarPantalla(RegistroFragment())
    }

=======
        etContrasena.text.clear()
    }
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
}