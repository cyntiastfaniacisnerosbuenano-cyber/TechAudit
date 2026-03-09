package com.abudsystem.techaudit

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.abudsystem.techaudit.adapter.LaboratorioAdapter
import com.abudsystem.techaudit.data.RetrofitClient
import com.abudsystem.techaudit.databinding.ActivityMainBinding
import com.abudsystem.techaudit.model.EquipoApiDto
import com.abudsystem.techaudit.model.Laboratorio
import com.abudsystem.techaudit.ui.AuditViewModel
import com.abudsystem.techaudit.ui.LaboratorioViewModel
import kotlinx.coroutines.launch
import java.util.UUID

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: LaboratorioAdapter

    private val laboratorioViewModel: LaboratorioViewModel by viewModels()
    private val auditViewModel: AuditViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()

        laboratorioViewModel.allLaboratorios.observe(this) { listaActualizada ->
            adapter.actualizarLista(listaActualizada)
        }

        binding.fabAgregar.setOnClickListener {
            crearLaboratorioDemo()
        }

        binding.btnSincronizar.setOnClickListener {
            sincronizarEquipos()
        }

        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setupRecyclerView() {
        adapter = LaboratorioAdapter(mutableListOf()) { laboratorioSeleccionado ->
            val intent = Intent(this, EquiposActivity::class.java)
            intent.putExtra("EXTRA_LAB", laboratorioSeleccionado)
            startActivity(intent)
        }

        binding.rvAuditoria.adapter = adapter
        binding.rvAuditoria.layoutManager = LinearLayoutManager(this)
    }

    private fun crearLaboratorioDemo() {
        val nuevoLaboratorio = Laboratorio(
            id = UUID.randomUUID().toString(),
            nombre = "Lab ${(1..100).random()}",
            edificio = "Bloque A"
        )
        laboratorioViewModel.insert(nuevoLaboratorio)
    }

    private fun sincronizarEquipos() {
        binding.progressBar.visibility = View.VISIBLE
        binding.btnSincronizar.isEnabled = false

        lifecycleScope.launch {
            try {
                val listaEquipos = auditViewModel.getAllItemsList()

                if (listaEquipos.isEmpty()) {
                    Toast.makeText(
                        this@MainActivity,
                        "No hay equipos para sincronizar",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@launch
                }

                for (equipo in listaEquipos) {
                    val dto = EquipoApiDto(
                        nombre = equipo.nombre,
                        estado = equipo.estado.name,
                        laboratorioId = equipo.laboratorioId
                    )

                    val response = RetrofitClient.api.postEquipo(dto)

                    if (!response.isSuccessful) {
                        val errorBody = response.errorBody()?.string()
                        throw Exception("Error HTTP ${response.code()} - $errorBody")
                    }
                }

                Toast.makeText(
                    this@MainActivity,
                    "Sincronización completada",
                    Toast.LENGTH_SHORT
                ).show()

            } catch (e: Exception) {
                Toast.makeText(
                    this@MainActivity,
                    "Error al sincronizar: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            } finally {
                binding.progressBar.visibility = View.GONE
                binding.btnSincronizar.isEnabled = true
            }
        }
    }
}