package com.example.appmovil.Vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
<<<<<<< HEAD
import android.widget.Toast
=======
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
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

<<<<<<< HEAD
        // Referencias a los controles
        val txtNombre = view.findViewById<TextView>(R.id.txt_nombre)
        val txtEmail = view.findViewById<TextView>(R.id.txt_email)
        val txtCarrera = view.findViewById<TextView>(R.id.txt_carrera)     // ✅ Nuevo
        val txtMatricula = view.findViewById<TextView>(R.id.txt_matricula) // ✅ Nuevo

        val btnEditar = view.findViewById<Button>(R.id.btn_editar_perfil)

        // Llenar datos desde SharedPrefManager
        context?.let { ctx ->
            txtNombre.text = SharedPrefManager.getUserName(ctx)
            txtEmail.text = SharedPrefManager.getUserEmail(ctx)
            txtCarrera.text = SharedPrefManager.getUserCarrera(ctx)     // ✅ Nuevo
            txtMatricula.text = SharedPrefManager.getUserMatricula(ctx) // ✅ Nuevo
        }

        btnEditar.setOnClickListener {
            Toast.makeText(context, "Próximamente: Editar Perfil", Toast.LENGTH_SHORT).show()
        }
    }
}
=======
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
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
