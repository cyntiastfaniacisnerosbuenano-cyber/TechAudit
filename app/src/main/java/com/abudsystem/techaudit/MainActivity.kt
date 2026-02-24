package com.abudsystem.techaudit

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.abudsystem.techaudit.adapter.AuditAdapter
import com.abudsystem.techaudit.model.AuditStatus
import com.abudsystem.techaudit.model.AuditItem
import com.abudsystem.techaudit.databinding.ActivityMainBinding
import java.util.UUID
import androidx.recyclerview.widget.LinearLayoutManager
import com.abudsystem.techaudit.DetailActivity
import com.abudsystem.techaudit.data.AuditDatabase


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private lateinit var adapter: AuditAdapter

    private lateinit var database: AuditDatabase



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        /*val datosMock = listOf(
            AuditItem(UUID.randomUUID().toString(), "laptop1","estante1","12-12-2026", AuditStatus.PENDIENTE,"unanota",),
            AuditItem(UUID.randomUUID().toString(), "laptop2","estante1","12-12-2026",
            AuditStatus.PENDIENTE,"unanota",),
            AuditItem(UUID.randomUUID().toString(), "laptop3","estante1","12-12-2026",
            AuditStatus.PENDIENTE,"unanota",),
            AuditItem(UUID.randomUUID().toString(), "laptop4","estante1","12-12-2026",
            AuditStatus.PENDIENTE,"unanota",)
        )*/

        database = (application as TechAuditApp).database



        //setupRecyclerView(datosMock)
        setupRecyclerView()

        cargarDatosDeBaseDeDatos()

        binding.fabAgregar.setOnClickListener {
            insertarRegistro()
        }




        enableEdgeToEdge()
        //setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setupRecyclerView(lista: MutableList<AuditItem>){
        // inicializar el adapter
        val adapter = AuditAdapter(lista) { itemSeleccionado ->
            // este lamda se ejecuta cuando se hace clicka la tarjeta

            //Toast.makeText(this, "seleccionaste ${itemSeleccionado.nombre}", Toast.LENGTH_SHORT)
             //   .show()

            //Toast.makeText(this, "itemSeleccionado.nombre, Toast.LENGTH_SHORT).show()

            //aqui debere navegar la pantalla de detalle

            val intent = android.content.Intent(this, DetailActivity::class.java)

            intent.putExtra("EXTRA_ITEM", itemSeleccionado)

            startActivity(intent)

        }
        binding.rvAuditoria.adapter = adapter

        binding.rvAuditoria.layoutManager = LinearLayoutManager(this)






    }


}