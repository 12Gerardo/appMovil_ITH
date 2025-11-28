package com.example.appmovil.Vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.appmovil.R

class RegistroFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Usa el layout que nos enviaste: fragment_registro.xml
        return inflater.inflate(R.layout.fragment_registro, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Asumiendo que quieres que el botón "Volver al Inicio de Sesión"
        // regrese a la pantalla de Login.
        val btnVolverLogin: Button? = view.findViewById(R.id.btn_volver_login)
        val btnRegistrarse: Button? = view.findViewById(R.id.btn_registrarse)

        // 1. Lógica para volver al Login
        btnVolverLogin?.setOnClickListener {
            // Regresa al fragmento anterior en la pila (LoginFragment)
            findNavController().popBackStack()
        }

        // 2. Lógica temporal para el botón de Registrarse
        // Aquí iría tu código para validar campos y llamar al Presentador/API de Registro.
        btnRegistrarse?.setOnClickListener {
            // TODO: Implementar validación de campos y llamada al API de Registro
            Toast.makeText(requireContext(), "Iniciando proceso de registro...", Toast.LENGTH_SHORT).show()
            // Si el registro es exitoso, podrías hacer:
            // findNavController().navigate(R.id.action_registroFragment_to_inicioFragment)
        }

        // Si necesitas que este fragmento también implemente un contrato (ContratoRegistro.Vista),
        // lo añadirías aquí y crearías un Presentador/Modelo de Registro.
    }
}