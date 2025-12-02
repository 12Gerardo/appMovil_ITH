<<<<<<< HEAD
package com.example.appmovil.Vistas // Ajusta el paquete si es necesario
=======
package com.example.appmovil.Vistas
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
<<<<<<< HEAD
import android.widget.*
import androidx.fragment.app.Fragment
import com.example.appmovil.R
import com.example.appmovil.modelos.Carrera
import com.example.appmovil.modelos.RespuestaCarreras
import com.example.appmovil.modelos.RespuestaLogin // O RespuestaRegistro
import com.example.appmovil.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RegistroFragment : Fragment() {

    // 1. Variables para los controles visuales
    private lateinit var spCarrera: Spinner
    private lateinit var etNombre: EditText
    private lateinit var etPaterno: EditText
    private lateinit var etMaterno: EditText
    private lateinit var etMatricula: EditText
    private lateinit var etAlias: EditText
    private lateinit var etEmail: EditText
    private lateinit var etTelefono: EditText
    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var btnRegistrar: Button
    private lateinit var btnVolver: Button

    // Lista vacía para cargar las carreras
    private var listaCarreras: List<Carrera> = ArrayList()

=======
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.appmovil.R

class RegistroFragment : Fragment() {

>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
<<<<<<< HEAD
        // Asegúrate que el nombre del layout sea el correcto
=======
        // Usa el layout que nos enviaste: fragment_registro.xml
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
        return inflater.inflate(R.layout.fragment_registro, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

<<<<<<< HEAD
        // 2. Enlazar variables con IDs del XML
        inicializarVistas(view)

        // 3. Cargar el Spinner automáticamente
        cargarCarrerasDesdeServidor()

        // 4. Configurar el botón de registrar
        btnRegistrar.setOnClickListener {
            validarYRegistrar()
        }

        // 5. Botón volver (opcional)
        btnVolver.setOnClickListener {
            activity?.onBackPressed()
        }
    }

    private fun inicializarVistas(view: View) {
        spCarrera = view.findViewById(R.id.sp_carrera)
        etNombre = view.findViewById(R.id.et_nombre)
        etPaterno = view.findViewById(R.id.et_paterno)
        etMaterno = view.findViewById(R.id.et_materno)
        etMatricula = view.findViewById(R.id.et_matricula)
        etAlias = view.findViewById(R.id.et_alias)
        etEmail = view.findViewById(R.id.et_email)
        etTelefono = view.findViewById(R.id.et_telefono)
        etPassword = view.findViewById(R.id.et_password)
        etConfirmPassword = view.findViewById(R.id.et_confirm_password) // Si lo agregaste al XML
        btnRegistrar = view.findViewById(R.id.btn_registrarse)
        btnVolver = view.findViewById(R.id.btn_volver_login)
    }

    private fun cargarCarrerasDesdeServidor() {
        // Llamamos al PHP obtener_carreras.php
        RetrofitClient.apiService.obtenerCarreras().enqueue(object : Callback<RespuestaCarreras> {
            override fun onResponse(call: Call<RespuestaCarreras>, response: Response<RespuestaCarreras>) {
                if (response.isSuccessful && response.body()?.success == true) {

                    listaCarreras = response.body()!!.data

                    // Crear adaptador y ponerlo en el Spinner
                    val adapter = ArrayAdapter(
                        requireContext(),
                        android.R.layout.simple_spinner_item,
                        listaCarreras
                    )
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                    spCarrera.adapter = adapter

                } else {
                    Toast.makeText(context, "No se cargaron las carreras", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<RespuestaCarreras>, t: Throwable) {
                Toast.makeText(context, "Error de red al cargar carreras", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun validarYRegistrar() {
        val nombre = etNombre.text.toString().trim()
        val paterno = etPaterno.text.toString().trim()
        val materno = etMaterno.text.toString().trim()
        val matricula = etMatricula.text.toString().trim()
        val alias = etAlias.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val telefono = etTelefono.text.toString().trim()
        val pass = etPassword.text.toString().trim()

        // Validación básica
        if (nombre.isEmpty() || paterno.isEmpty() || matricula.isEmpty() || email.isEmpty() || pass.isEmpty()) {
            Toast.makeText(context, "Llene los campos obligatorios", Toast.LENGTH_SHORT).show()
            return
        }

        // Obtener ID de la carrera del Spinner
        val carreraSeleccionada = spCarrera.selectedItem as? Carrera
        val idCarrera = carreraSeleccionada?.id_carrera ?: 1 // Default 1 si falla

        // Llamada a Retrofit
        val call = RetrofitClient.apiService.registrarUsuario(
            nombre, paterno, materno, matricula, idCarrera, alias, email, telefono, pass
        )

        call.enqueue(object : Callback<RespuestaLogin> {
            override fun onResponse(call: Call<RespuestaLogin>, response: Response<RespuestaLogin>) {
                if (response.isSuccessful && response.body()?.success == true) {
                    Toast.makeText(context, "¡Registro Exitoso!", Toast.LENGTH_LONG).show()
                    // Aquí podrías cerrar el fragmento o ir al Login
                    activity?.onBackPressed()
                } else {
                    val msg = response.body()?.message ?: "Error desconocido"
                    Toast.makeText(context, "Error: $msg", Toast.LENGTH_LONG).show()
                }
            }

            override fun onFailure(call: Call<RespuestaLogin>, t: Throwable) {
                Toast.makeText(context, "Fallo de conexión: ${t.message}", Toast.LENGTH_LONG).show()
            }
        })
=======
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
>>>>>>> 218c30587a8796e917c7662cff8392c1298ea632
    }
}