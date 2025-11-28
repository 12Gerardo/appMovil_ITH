package com.example.appmovil.Vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.appmovil.R
import com.example.appmovil.util.SharedPrefManager

class PerfilFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_perfil, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val txtNombre = view.findViewById<TextView>(R.id.txt_nombre)
        val txtEmail = view.findViewById<TextView>(R.id.txt_email)
        val btnCerrarSesion = view.findViewById<Button>(R.id.btn_cerrar_sesion)

        context?.let {
            txtNombre.text = SharedPrefManager.getUserName(it)
            txtEmail.text = SharedPrefManager.getUserEmail(it)
        }

        btnCerrarSesion.setOnClickListener {
            context?.let { SharedPrefManager.logout(it) }
        }
    }
}
