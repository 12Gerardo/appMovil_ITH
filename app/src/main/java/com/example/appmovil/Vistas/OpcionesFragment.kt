package com.example.appmovil.Vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.widget.SwitchCompat
import androidx.fragment.app.Fragment
import com.example.appmovil.R
import com.example.appmovil.util.SharedPrefManager

class OpcionesFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_opciones, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // CONFIGURACIÓN DE CUENTA - Botones
        val btnEditarPerfil = view.findViewById<Button>(R.id.btn_editar_perfil_opciones)
        val btnCambiarPassword = view.findViewById<Button>(R.id.btn_cambiar_password)
        val btnMetodosPago = view.findViewById<Button>(R.id.btn_metodos_pago)

        // NOTIFICACIONES - Switches
        val switchNotifPedidos = view.findViewById<SwitchCompat>(R.id.switch_notif_pedidos)
        val switchNotifPromociones = view.findViewById<SwitchCompat>(R.id.switch_notif_promociones)
        val switchNotifMenu = view.findViewById<SwitchCompat>(R.id.switch_notif_menu)

        // PREFERENCIAS - Spinners y Switch
        val spinnerIdioma = view.findViewById<Spinner>(R.id.spinner_idioma)
        val spinnerVista = view.findViewById<Spinner>(R.id.spinner_vista)
        val switchInfoNutricional = view.findViewById<SwitchCompat>(R.id.switch_info_nutricional)

        // BOTÓN CERRAR SESIÓN
        val btnCerrarSesion = view.findViewById<Button>(R.id.btn_cerrar_sesion_opciones)

        // CONFIGURAR SPINNERS
        configurarSpinners(spinnerIdioma, spinnerVista)

        // CONFIGURAR LISTENERS
        configurarListeners(
            btnEditarPerfil,
            btnCambiarPassword,
            btnMetodosPago,
            switchNotifPedidos,
            switchNotifPromociones,
            switchNotifMenu,
            switchInfoNutricional,
            btnCerrarSesion
        )
    }

    private fun configurarSpinners(spinnerIdioma: Spinner, spinnerVista: Spinner) {
        // Configurar spinner de idioma
        val idiomas = arrayOf("Español", "English")
        val adapterIdioma = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, idiomas)
        adapterIdioma.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerIdioma.adapter = adapterIdioma

        // Configurar spinner de vista
        val vistas = arrayOf("Inicio", "Productos", "Carrito")
        val adapterVista = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, vistas)
        adapterVista.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerVista.adapter = adapterVista
    }

    private fun configurarListeners(
        btnEditarPerfil: Button,
        btnCambiarPassword: Button,
        btnMetodosPago: Button,
        switchNotifPedidos: SwitchCompat,
        switchNotifPromociones: SwitchCompat,
        switchNotifMenu: SwitchCompat,
        switchInfoNutricional: SwitchCompat,
        btnCerrarSesion: Button
    ) {
        btnEditarPerfil.setOnClickListener {
            // Navegar a editar perfil
            // findNavController().navigate(R.id.editarPerfilFragment)
        }

        btnCambiarPassword.setOnClickListener {
            // Navegar a cambiar contraseña
            // findNavController().navigate(R.id.cambiarPasswordFragment)
        }

        btnMetodosPago.setOnClickListener {
            // Navegar a métodos de pago
            // findNavController().navigate(R.id.metodosPagoFragment)
        }

        btnCerrarSesion.setOnClickListener {
            context?.let { ctx ->
                SharedPrefManager.logout(ctx)
                // Navegar al login
                // findNavController().navigate(R.id.loginFragment)
            }
        }

        // Listeners para switches (opcional)
        switchNotifPedidos.setOnCheckedChangeListener { _, isChecked ->
            // Guardar preferencia de notificaciones
        }

        switchNotifPromociones.setOnCheckedChangeListener { _, isChecked ->
            // Guardar preferencia de promociones
        }

        switchNotifMenu.setOnCheckedChangeListener { _, isChecked ->
            // Guardar preferencia de menú semanal
        }

        switchInfoNutricional.setOnCheckedChangeListener { _, isChecked ->
            // Guardar preferencia de información nutricional
        }
    }
}