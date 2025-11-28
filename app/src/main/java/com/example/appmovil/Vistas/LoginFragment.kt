package com.example.appmovil.Vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.appmovil.MainActivity
import com.example.appmovil.R
import com.example.appmovil.contratos.ContratoLogin
import com.example.appmovil.modelos.RespuestaLogin
import com.example.appmovil.presentadores.LoginPresentador
import com.example.appmovil.util.SharedPrefManager

// Importamos los fragments de destino
import com.example.appmovil.Vistas.DashboardFragment
import com.example.appmovil.Vistas.InicioFragment

class LoginFragment : Fragment(), ContratoLogin.Vista {

    private lateinit var etAlias: EditText
    private lateinit var etContrasena: EditText
    private lateinit var btnLogin: Button
    private lateinit var tvRegistrarse: TextView
    private lateinit var presentador: LoginPresentador

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_login, container, false)

        etAlias = view.findViewById(R.id.et_email_login)
        etContrasena = view.findViewById(R.id.et_password_login)
        btnLogin = view.findViewById(R.id.btn_login)
        tvRegistrarse = view.findViewById(R.id.tv_registrarse_login)

        presentador = LoginPresentador(this, requireContext())

        btnLogin.setOnClickListener {
            val alias = etAlias.text.toString().trim()
            val pass = etContrasena.text.toString().trim()
            presentador.realizarLogin(alias, pass)
        }

        tvRegistrarse.setOnClickListener {
            irARegistro()
        }

        return view
    }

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
    }

    override fun mostrarErrorLogin(mensaje: String) {
        Toast.makeText(requireContext(), mensaje, Toast.LENGTH_SHORT).show()
    }

    override fun irAPantallaPrincipal() {
        (activity as? MainActivity)?.cambiarPantalla(InicioFragment(), R.id.nav_inicio)
    }

    override fun irARegistro() {
        (activity as? MainActivity)?.cambiarPantalla(RegistroFragment())
    }

}