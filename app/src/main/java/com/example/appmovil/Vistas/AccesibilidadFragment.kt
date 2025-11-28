package com.example.appmovil.Vistas

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.SeekBar
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.widget.SwitchCompat
import androidx.fragment.app.Fragment
import com.example.appmovil.R

class AccesibilidadFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_accesibilidad, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Inicializar vistas
        val seekBarTamano = view.findViewById<SeekBar>(R.id.seekbar_tamano_texto)
        val spinnerFuente = view.findViewById<Spinner>(R.id.spinner_fuente)
        val switchModoOscuro = view.findViewById<SwitchCompat>(R.id.switch_modo_oscuro)
        val btnContrasteNormal = view.findViewById<Button>(R.id.btn_contraste_normal)
        val btnContrasteAlto = view.findViewById<Button>(R.id.btn_contraste_alto)
        val btnContrasteInvertido = view.findViewById<Button>(R.id.btn_contraste_invertido)
        val btnGuardar = view.findViewById<Button>(R.id.btn_guardar_accesibilidad)
        val btnReset = view.findViewById<Button>(R.id.btn_reset_accesibilidad)

        // Configurar spinner de fuentes
        val fuentes = arrayOf("Fuente Predeterminada", "Fuente Sans Serif", "Fuente Serif", "Fuente Monospace")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, fuentes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerFuente.adapter = adapter

        // Configurar listeners
        configurarListeners(
            seekBarTamano,
            switchModoOscuro,
            btnContrasteNormal,
            btnContrasteAlto,
            btnContrasteInvertido,
            btnGuardar,
            btnReset
        )
    }

    private fun configurarListeners(
        seekBarTamano: SeekBar,
        switchModoOscuro: SwitchCompat,
        btnContrasteNormal: Button,
        btnContrasteAlto: Button,
        btnContrasteInvertido: Button,
        btnGuardar: Button,
        btnReset: Button
    ) {

        // LISTENER para botones de contraste
        btnContrasteNormal.setOnClickListener {
            cambiarContraste("normal")
        }

        btnContrasteAlto.setOnClickListener {
            cambiarContraste("alto")
        }

        btnContrasteInvertido.setOnClickListener {
            cambiarContraste("invertido")
        }

        // LISTENER para seekbar de tamaño
        seekBarTamano.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                // Cambiar tamaño de texto según el progreso
                when (progress) {
                    0 -> cambiarTamanoTexto("pequeno")
                    1 -> cambiarTamanoTexto("normal")
                    2 -> cambiarTamanoTexto("grande")
                    3 -> cambiarTamanoTexto("muy_grande")
                }
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // LISTENER para modo oscuro
        switchModoOscuro.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                activarModoOscuro()
            } else {
                desactivarModoOscuro()
            }
        }

        // LISTENER para guardar
        btnGuardar.setOnClickListener {
            guardarPreferencias()
            Toast.makeText(requireContext(), "Preferencias guardadas", Toast.LENGTH_SHORT).show()
        }

        // LISTENER para reset
        btnReset.setOnClickListener {
            seekBarTamano.progress = 1
            switchModoOscuro.isChecked = false
            Toast.makeText(requireContext(), "Preferencias restablecidas", Toast.LENGTH_SHORT).show()
        }
    }

    private fun cambiarContraste(tipo: String) {
        // Implementar cambio de contraste
        Toast.makeText(requireContext(), "Contraste cambiado a: $tipo", Toast.LENGTH_SHORT).show()
    }

    private fun cambiarTamanoTexto(tamano: String) {
        // Implementar cambio de tamaño de texto
        // Toast.makeText(requireContext(), "Tamaño de texto: $tamano", Toast.LENGTH_SHORT).show()
    }

    private fun activarModoOscuro() {
        // Implementar modo oscuro
        Toast.makeText(requireContext(), "Modo oscuro activado", Toast.LENGTH_SHORT).show()
    }

    private fun desactivarModoOscuro() {
        // Implementar desactivar modo oscuro
        Toast.makeText(requireContext(), "Modo oscuro desactivado", Toast.LENGTH_SHORT).show()
    }

    private fun guardarPreferencias() {
        // Guardar preferencias en SharedPreferences
        // SharedPrefManager.guardarPreferenciasAccesibilidad(...)
    }
}