package com.abudsystem.techaudit

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.abudsystem.techaudit.databinding.ActivityAddEditBinding
import com.abudsystem.techaudit.model.AuditItem
import com.abudsystem.techaudit.model.AuditStatus
import kotlinx.coroutines.launch
import java.util.Date
import java.util.UUID

class AddEditActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditBinding

    private var itemEditar: AuditItem? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAddEditBinding.inflate(layoutInflater)
        setContentView(binding.root)


        if(intent.hasExtra("EXTRA_ITEM_EDITAR")){
            itemEditar = if (android.os.Build.VERSION.SDK_INT >= 33){
                intent.getParcelableExtra("EXTRA_ITEM_EDITAR", AuditItem::class.java)
            }else {
                @Suppress("DEPRECATION")
                intent.getParcelableExtra("EXTRA_ITEM_EDITAR")
            }
        }

        itemEditar?.let {
            item -> binding.etNombre.setText(item.nombre)
            binding.etUbicacion.setText(item.ubicacion)
            binding.etNotas.setText(item.notas)

            val posicionSpinner = AuditStatus.values().indexOf(item.estado)
            binding.spEstado.setSelection(posicionSpinner)
        }

            enableEdgeToEdge()
        //setContentView(R.layout.activity_add_edit)
        ViewCompat.setOnApplyWindowInsetsListener( binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupSpinner()

        binding.btnGuardar.setOnClickListener {
            //guardarRegistro()
            guardarOActualizar()
        }

    }

    private fun setupSpinner() {
        // Truco: Convertimos el Enum a una lista de Strings para el Spinner
        val estados = AuditStatus.values() // [PENDIENTE, OPERATIVO, ...]

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            estados
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        binding.spEstado.adapter = adapter
    }

    /*
    private fun guardarRegistro() {
        // A. Capturar textos
        val nombre = binding.etNombre.text.toString()
        val ubicacion = binding.etUbicacion.text.toString()
        val notas = binding.etNotas.text.toString()

        // B. Validar (Regla de Negocio)
        if (nombre.isBlank() || ubicacion.isBlank()) {
            Toast.makeText(this, "Nombre y Ubicación son obligatorios", Toast.LENGTH_SHORT).show()
            return
        }

        // C. Obtener el Estado seleccionado del Spinner
        // El Spinner nos da la posición (0, 1, 2...), la usamos para buscar en el Enum
        val estadoSeleccionado = binding.spEstado.selectedItem as AuditStatus

        // D. Crear el objeto
        val nuevoItem = AuditItem(
            id = UUID.randomUUID().toString(),
            nombre = nombre,
            ubicacion = ubicacion,
            fechaRegistro = Date().toString(), // Fecha de hoy
            estado = estadoSeleccionado,
            notas = notas
        )

        // E. Guardar en BD (Corutina)
        val database = (application as TechAuditApp).database

        lifecycleScope.launch {
            database.auditDao().insert(nuevoItem)

            // F. Cerrar y volver
            Toast.makeText(this@AddEditActivity, "Guardado!", Toast.LENGTH_SHORT).show()
            finish() // Esto cierra la actividad y nos regresa al Main
        }
    }

*/

    /*
    private fun guardarOActualizar(){
        val nombre = binding.etNombre.text.toString()
        val ubicacion = binding.etUbicacion.text.toString()
        val notas = binding.etNotas.text.toString()

        if (nombre.isBlank() || ubicacion.isBlank()){
            Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show()
            return
    }

        val estadoSeleccionado = binding.spEstado.selectedItem as AuditStatus


        val database = (application as TechAuditApp).database

        lifecycleScope.launch {
            if (itemEditar != null){
            // crear
                val nuevoItem = AuditItem(
                    id = UUID.randomUUID().toString(),
                    nombre = nombre,
                    ubicacion = ubicacion,
                    fechaRegistro = Date().toString(),
                    estado = AuditStatus.PENDIENTE,
                    notas = notas,
                )

                database.auditDao().insert(nuevoItem)
                Toast.makeText(this@AddEditActivity, "Equipo insertado", Toast.LENGTH_SHORT).show()
            }else{
                val itemActualizado = itemEditar!!.copy(
                    nombre = nombre,
                    ubicacion = ubicacion,
                    estado = estadoSeleccionado,
                    notas = notas
                )

                database.auditDao().update(itemActualizado)

                Toast.makeText(this@AddEditActivity, "Equipo actualizado", Toast.LENGTH_SHORT).show()

            }

            finish()
        }



     */

    private fun guardarOActualizar() {
        val nombre = binding.etNombre.text.toString().trim()
        val ubicacion = binding.etUbicacion.text.toString().trim()
        val notas = binding.etNotas.text.toString().trim()

        if (nombre.isBlank() || ubicacion.isBlank()) {
            Toast.makeText(this, "Nombre y Ubicación son obligatorios", Toast.LENGTH_SHORT).show()
            return
        }

        val estadoSeleccionado = binding.spEstado.selectedItem as AuditStatus
        val database = (application as TechAuditApp).database

        lifecycleScope.launch {
            if (itemEditar == null) {
                // CASO 1: CREAR NUEVO (itemEditar es nulo)
                val nuevoItem = AuditItem(
                    id = UUID.randomUUID().toString(),
                    nombre = nombre,
                    ubicacion = ubicacion,
                    fechaRegistro = Date().toString(),
                    estado = estadoSeleccionado, // Usamos el del spinner
                    notas = notas
                )
                database.auditDao().insert(nuevoItem)
                Toast.makeText(this@AddEditActivity, "Equipo guardado", Toast.LENGTH_SHORT).show()
            } else {
                // CASO 2: ACTUALIZAR (itemEditar NO es nulo)
                // Usamos .copy() sobre el objeto que ya tenemos
                val itemActualizado = itemEditar!!.copy(
                    nombre = nombre,
                    ubicacion = ubicacion,
                    estado = estadoSeleccionado,
                    notas = notas
                )
                database.auditDao().update(itemActualizado)
                Toast.makeText(this@AddEditActivity, "Equipo actualizado", Toast.LENGTH_SHORT).show()
            }
            finish() // Volver a la lista
        }
    }

}