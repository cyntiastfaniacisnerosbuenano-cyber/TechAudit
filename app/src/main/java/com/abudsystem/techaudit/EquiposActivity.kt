package com.abudsystem.techaudit

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.abudsystem.techaudit.adapter.AuditAdapter
import com.abudsystem.techaudit.databinding.ActivityMainBinding
import com.abudsystem.techaudit.model.Laboratorio
import com.abudsystem.techaudit.ui.AuditViewModel

class EquiposActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: AuditAdapter
    private val viewModel: AuditViewModel by viewModels()

    private var laboratorio: Laboratorio? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        laboratorio = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra("EXTRA_LAB", Laboratorio::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("EXTRA_LAB")
        }

        title = laboratorio?.nombre ?: "Equipos"

        setupRecyclerView()
        configurarDeslizarParaBorrar()

        laboratorio?.let { lab ->
            viewModel.getItemsByLaboratorio(lab.id).observe(this) { listaActualizada ->
                adapter.actualizarLista(listaActualizada)
            }
        }

        binding.fabAgregar.setOnClickListener {
            val intent = Intent(this, AddEditActivity::class.java)
            intent.putExtra("EXTRA_LAB_ID", laboratorio?.id)
            startActivity(intent)
        }

        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setupRecyclerView() {
        adapter = AuditAdapter(mutableListOf()) { itemSeleccionado ->
            val intent = Intent(this, AddEditActivity::class.java)
            intent.putExtra("EXTRA_ITEM_EDITAR", itemSeleccionado)
            intent.putExtra("EXTRA_LAB_ID", laboratorio?.id)
            startActivity(intent)
        }

        binding.rvAuditoria.adapter = adapter
        binding.rvAuditoria.layoutManager = LinearLayoutManager(this)
    }

    private fun configurarDeslizarParaBorrar() {
        val swipeHandler = object : ItemTouchHelper.SimpleCallback(
            0,
            ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ) {
            override fun onMove(
                r: RecyclerView,
                v: RecyclerView.ViewHolder,
                t: RecyclerView.ViewHolder
            ): Boolean = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val posicion = viewHolder.adapterPosition
                val itemABorrar = adapter.listaAuditoria[posicion]

                AlertDialog.Builder(this@EquiposActivity)
                    .setTitle("Confirmar eliminación")
                    .setMessage("¿Deseas eliminar el equipo '${itemABorrar.nombre}'?")
                    .setPositiveButton("Sí") { _, _ ->
                        viewModel.delete(itemABorrar)
                        Toast.makeText(
                            this@EquiposActivity,
                            "Equipo eliminado",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                    .setNegativeButton("No") { _, _ ->
                        adapter.notifyItemChanged(posicion)
                    }
                    .setCancelable(false)
                    .show()
            }
        }

        ItemTouchHelper(swipeHandler).attachToRecyclerView(binding.rvAuditoria)
    }
}