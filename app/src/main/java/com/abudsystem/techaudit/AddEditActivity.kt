package com.abudsystem.techaudit

import android.os.Build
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

        setupSpinner()
        cargarItemSiExiste()

        binding.btnGuardar.setOnClickListener {
            guardarOActualizar()
        }

        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setupSpinner() {
        val estados = AuditStatus.values()

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            estados
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spEstado.adapter = adapter
    }

    private fun cargarItemSiExiste() {
        if (intent.hasExtra("EXTRA_ITEM_EDITAR")) {
            itemEditar = if (Build.VERSION.SDK_INT >= 33) {
                intent.getParcelableExtra("EXTRA_ITEM_EDITAR", AuditItem::class.java)
            } else {
                @Suppress("DEPRECATION")
                intent.getParcelableExtra("EXTRA_ITEM_EDITAR")
            }
        }

        itemEditar?.let { item ->
            binding.etNombre.setText(item.nombre)
            binding.etUbicacion.setText(item.ubicacion)
            binding.etNotas.setText(item.notas)

            val posicionSpinner = AuditStatus.values().indexOf(item.estado)
            binding.spEstado.setSelection(posicionSpinner)
        }
    }

    private fun guardarOActualizar() {
        val nombre = binding.etNombre.text.toString().trim()
        val ubicacion = binding.etUbicacion.text.toString().trim()
        val notas = binding.etNotas.text.toString().trim()

        if (nombre.isBlank() || ubicacion.isBlank()) {
            Toast.makeText(this, "Nombre y Ubicación son obligatorios", Toast.LENGTH_SHORT).show()
            return
        }

        val estadoSeleccionado = binding.spEstado.selectedItem as AuditStatus
        val laboratorioId = intent.getStringExtra("EXTRA_LAB_ID") ?: ""
        val database = (application as TechAuditApp).database

        lifecycleScope.launch {
            if (itemEditar == null) {
                val nuevoItem = AuditItem(
                    id = UUID.randomUUID().toString(),
                    nombre = nombre,
                    estado = estadoSeleccionado,
                    laboratorioId = laboratorioId,
                    ubicacion = ubicacion,
                    fechaRegistro = Date().toString(),
                    notas = notas,
                    fotoUri = null
                )

                database.auditDao().insert(nuevoItem)
                Toast.makeText(this@AddEditActivity, "Equipo guardado", Toast.LENGTH_SHORT).show()
            } else {
                val itemActualizado = itemEditar!!.copy(
                    nombre = nombre,
                    estado = estadoSeleccionado,
                    laboratorioId = itemEditar!!.laboratorioId,
                    ubicacion = ubicacion,
                    notas = notas
                )

                database.auditDao().update(itemActualizado)
                Toast.makeText(this@AddEditActivity, "Equipo actualizado", Toast.LENGTH_SHORT).show()
            }

            finish()
        }
    }
}