package com.jesus.examen1ertrimestre.activities

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.jesus.examen1ertrimestre.R
import com.jesus.examen1ertrimestre.databinding.ActivityNuevaPlantaBinding
import com.jesus.examen1ertrimestre.model.EstadoSalud
import com.jesus.examen1ertrimestre.model.Planta
import java.util.Calendar

class NuevaPlantaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNuevaPlantaBinding

    private var fechaUltimoRiego = ""
    private var horaUltimoRiego = ""

    private var imagenSeleccionada = R.drawable.ic_plant

    private val nombresImagenes = arrayOf(
        "Imagen genérica",
        "Monstera",
        "Sansevieria",
        "Pothos",
        "Ficus",
        "Cactus"
    )

    private val imagenes = intArrayOf(
        R.drawable.ic_plant,
        R.drawable.planta_monstera,
        R.drawable.planta_sansevieria,
        R.drawable.planta_pothos,
        R.drawable.planta_ficus,
        R.drawable.planta_cactus
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        binding = ActivityNuevaPlantaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { view, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Nueva planta"

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_dropdown_item_1line,
            nombresImagenes
        )

        binding.actvImagen.setAdapter(adapter)

        binding.actvImagen.setDropDownBackgroundDrawable(
            ColorDrawable(Color.parseColor("#E9DFF8"))
        )

        binding.actvImagen.setText(nombresImagenes[0], false)

        binding.ivPreview.setImageResource(imagenSeleccionada)

        binding.actvImagen.setOnItemClickListener { _, _, position, _ ->
            imagenSeleccionada = imagenes[position]
            binding.ivPreview.setImageResource(imagenSeleccionada)
        }

        val hoy = Calendar.getInstance()

        fechaUltimoRiego = formatearFecha(
            hoy.get(Calendar.YEAR),
            hoy.get(Calendar.MONTH) + 1,
            hoy.get(Calendar.DAY_OF_MONTH)
        )

        horaUltimoRiego = formatearHora(
            hoy.get(Calendar.HOUR_OF_DAY),
            hoy.get(Calendar.MINUTE)
        )

        binding.btnFecha.text = getString(R.string.seleccionar_fecha)
        binding.btnHora.text = getString(R.string.seleccionar_hora)

        binding.btnFecha.setOnClickListener {
            elegirFecha()
        }

        binding.btnHora.setOnClickListener {
            elegirHora()
        }

        binding.btnGuardar.setOnClickListener {
            guardar()
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }

        return super.onOptionsItemSelected(item)
    }

    private fun elegirFecha() {
        val actual = Calendar.getInstance()

        DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->

                fechaUltimoRiego = formatearFecha(
                    year,
                    month + 1,
                    dayOfMonth
                )

                binding.btnFecha.text =
                    getString(R.string.fecha, formatearFechaVisible(fechaUltimoRiego))
            },
            actual.get(Calendar.YEAR),
            actual.get(Calendar.MONTH),
            actual.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun elegirHora() {
        val actual = Calendar.getInstance()

        TimePickerDialog(
            this,
            { _, hourOfDay, minute ->

                horaUltimoRiego = formatearHora(
                    hourOfDay,
                    minute
                )

                binding.btnHora.text = getString(R.string.hora, horaUltimoRiego)
            },
            actual.get(Calendar.HOUR_OF_DAY),
            actual.get(Calendar.MINUTE),
            true
        ).show()
    }

    private fun guardar() {
        val nombre = binding.etNombre.text.toString().trim()
        val ubicacion = binding.etUbicacion.text.toString().trim()
        val notas = binding.etNotas.text.toString().trim()

        if (nombre.isEmpty() || ubicacion.isEmpty()) {
            Toast.makeText(
                this,
                R.string.campos_obligatorios,
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val nueva = Planta(
            id = "nueva-" + System.currentTimeMillis(),
            nombre = nombre,
            ubicacion = ubicacion,
            notas = notas,
            fechaUltimoRiego = fechaUltimoRiego,
            horaUltimoRiego = horaUltimoRiego,
            estadoSalud = EstadoSalud.SALUDABLE,
            imagen = imagenSeleccionada
        )

        val resultado = Intent().putExtra(
            MainActivity.EXTRA_PLANTA,
            nueva
        )

        setResult(RESULT_OK, resultado)
        finish()
    }

    private fun formatearFecha(
        year: Int,
        month: Int,
        dayOfMonth: Int
    ): String {
        return String.format(
            "%04d-%02d-%02d",
            year,
            month,
            dayOfMonth
        )
    }

    private fun formatearFechaVisible(fecha: String): String {
        val partes = fecha.split("-")
        return "${partes[2]}/${partes[1]}/${partes[0]}"
    }

    private fun formatearHora(
        hourOfDay: Int,
        minute: Int
    ): String {
        return String.format("%02d:%02d", hourOfDay, minute)
    }
}
