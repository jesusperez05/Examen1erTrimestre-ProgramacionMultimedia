package com.jesus.examen1ertrimestre.activities

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import com.jesus.examen1ertrimestre.adapter.PlantaAdapter
import com.jesus.examen1ertrimestre.databinding.ActivityMainBinding
import com.jesus.examen1ertrimestre.model.EstadoSalud
import com.jesus.examen1ertrimestre.model.Planta
import com.jesus.examen1ertrimestre.provider.PlantaProvider

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: PlantaAdapter
    private lateinit var layoutManager: LinearLayoutManager
    private val listaPlantas: MutableList<Planta> = mutableListOf()

    private lateinit var nuevaPlantaLauncher: ActivityResultLauncher<Intent>
    private lateinit var detalleLauncher: ActivityResultLauncher<Intent>

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        listaPlantas.addAll(PlantaProvider.cargarLista())

        layoutManager = LinearLayoutManager(this)
        binding.rvPlantas.layoutManager = layoutManager
        binding.rvPlantas.setHasFixedSize(true)
        binding.rvPlantas.itemAnimator = DefaultItemAnimator()
        adapter = PlantaAdapter { planta -> onItemSelected(planta) }
        binding.rvPlantas.adapter = adapter
        binding.btnAddPlanta.setOnClickListener {
            nuevaPlantaLauncher.launch(Intent(this, NuevaPlantaActivity::class.java))
        }
        mostrarOrdenado()

        nuevaPlantaLauncher = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            if (result.resultCode == RESULT_OK) {
                val nueva = result.data?.getSerializableExtra(EXTRA_PLANTA, Planta::class.java)
                if (nueva != null) {
                    listaPlantas.add(nueva)
                    mostrarOrdenado()
                }
            }
        }

        detalleLauncher = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            if (result.resultCode == RESULT_OK) {
                val actualizada =
                    result.data?.getSerializableExtra(EXTRA_PLANTA, Planta::class.java)
                if (actualizada != null) {
                    val index = listaPlantas.indexOfFirst { it.id == actualizada.id }
                    if (index >= 0) listaPlantas[index] = actualizada
                    mostrarOrdenado()
                }
            }
        }

        setupSwipeRefresh()
    }

    private fun onItemSelected(planta: Planta) {
        val intent = Intent(this, PlantaDetalleActivity::class.java)
        intent.putExtra(EXTRA_PLANTA, planta)
        detalleLauncher.launch(intent)
    }

    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener {
            mostrarOrdenado()
            binding.swipeRefresh.isRefreshing = false
        }
    }

    private fun mostrarOrdenado() {
        adapter.submitList(ordenar(listaPlantas))
    }

    private fun ordenar(lista: List<Planta>): List<Planta> =
        lista.sortedWith(
            compareBy<Planta> { if (it.estadoSalud == EstadoSalud.NECESITA_ATENCION) 0 else 1 }
                .thenBy { it.fechaUltimoRiego }
                .thenBy { it.horaUltimoRiego }
        )

    companion object {
        const val EXTRA_PLANTA = "planta"
    }
}
