package com.abudsystem.techaudit

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.ItemTouchHelper
import com.abudsystem.techaudit.adapter.AuditAdapter
import com.abudsystem.techaudit.model.AuditStatus
import com.abudsystem.techaudit.model.AuditItem
import com.abudsystem.techaudit.databinding.ActivityMainBinding
import java.util.UUID
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.abudsystem.techaudit.DetailActivity
import com.abudsystem.techaudit.data.AuditDatabase
import com.abudsystem.techaudit.ui.AuditViewModel
import kotlinx.coroutines.launch
import java.util.Date
import kotlin.text.insert


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private lateinit var adapter: AuditAdapter

    //private lateinit var database: AuditDatabase

    private val viewModel: AuditViewModel by viewModels ()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupRecyclerView()
        configurarDeslizarParaBorrar()


        /*val datosMock = listOf(
            AuditItem(UUID.randomUUID().toString(), "laptop1","estante1","12-12-2026", AuditStatus.PENDIENTE,"unanota",),
            AuditItem(UUID.randomUUID().toString(), "laptop2","estante1","12-12-2026",
            AuditStatus.PENDIENTE,"unanota",),
            AuditItem(UUID.randomUUID().toString(), "laptop3","estante1","12-12-2026",
            AuditStatus.PENDIENTE,"unanota",),
            AuditItem(UUID.randomUUID().toString(), "laptop4","estante1","12-12-2026",
            AuditStatus.PENDIENTE,"unanota",)
        )*/

        //database = (application as TechAuditApp).database



        viewModel.allItems.observe(this) { listaActualizada ->
            adapter.actualizarLista(listaActualizada)
        }




        //setupRecyclerView(datosMock)


        //cargarDatosDeBaseDeDatos()



        binding.fabAgregar.setOnClickListener {
            //insertarRegistro()
            val intent = Intent(this, AddEditActivity::class.java)
            startActivity(intent)
        }




        enableEdgeToEdge()
        //setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setupRecyclerView(){
        // inicializar el adapter
        val adapter = AuditAdapter( mutableListOf() ) { itemSeleccionado ->
            // este lamda se ejecuta cuando se hace clicka la tarjeta

            //Toast.makeText(this, "seleccionaste ${itemSeleccionado.nombre}", Toast.LENGTH_SHORT)
             //   .show()

            //Toast.makeText(this, "itemSeleccionado.nombre, Toast.LENGTH_SHORT).show()

            //aqui debere navegar la pantalla de detalle

            //val intent = android.content.Intent(this, DetailActivity::class.java)

            val intent = android.content.Intent(this, AddEditActivity::class.java)

            intent.putExtra("EXTRA_ITEM", itemSeleccionado)

            startActivity(intent)

        }
        binding.rvAuditoria.adapter = adapter

        binding.rvAuditoria.layoutManager = LinearLayoutManager(this)

    }

    /*
    private fun cargarDatosDeBaseDeDatos(){
        lifecycleScope.launch {
            val datos = database.auditDao().getAllItems()

            if (datos.isEmpty()){
                Toast.makeText(this@MainActivity, "Base de datos vacia", Toast.LENGTH_SHORT).show()
            }else{
                adapter.actualizarLista(datos)
            }
        }


    }


     */
    /*
    private fun insertarRegistro(){


        val nuevoItem = AuditItem(
            id = UUID.randomUUID().toString(),
            nombre = "nuevo equipo #${(0 .. 100).random()}",
            ubicacion = "Recepcion",
            fechaRegistro = Date().toString(),
            estado = AuditStatus.PENDIENTE,
            notas = "una nota",
        )

        lifecycleScope.launch {
            //database.auditDao().insert(nuevoItem)
            database.auditDao().insert(nuevoItem)
            Toast.makeText(this@MainActivity, "Registro insertado", Toast.LENGTH_SHORT).show()
            cargarDatosDeBaseDeDatos()

        }


    }

     */


    override fun onResume() {
        super.onResume()
        //cargarDatosDeBaseDeDatos()
    }

    private fun configurarDeslizarParaBorrar() {
        val swipeHandler = object : ItemTouchHelper.SimpleCallback(
            0, // No nos importa mover arriba/abajo
            ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT // Permitir deslizar a izq y der
        ) {
            override fun onMove(r: RecyclerView, v: RecyclerView.ViewHolder, t: RecyclerView.ViewHolder): Boolean = false

            // Este método se dispara cuando el usuario suelta el dedo tras deslizar
            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val posicion = viewHolder.adapterPosition
                val itemABorrar = adapter.listaAuditoria[posicion]

                /*
                lifecycleScope.launch {
                    // 1. Borrar de la Base de Datos
                    database.auditDao().delete(itemABorrar)

                    // 2. Borrar de la pantalla (Animación fluida)
                    adapter.listaAuditoria.removeAt(posicion)
                    adapter.notifyItemRemoved(posicion)
                     }
 */

                viewModel.delete(itemABorrar)
                    Toast.makeText(this@MainActivity, "Equipo Eliminado", Toast.LENGTH_SHORT).show()
            }
        }

        // Conectamos este comportamiento a nuestra lista
        val itemTouchHelper = ItemTouchHelper(swipeHandler)
        itemTouchHelper.attachToRecyclerView(binding.rvAuditoria)
    }
}



