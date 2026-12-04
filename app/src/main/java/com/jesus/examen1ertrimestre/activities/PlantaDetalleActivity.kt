package com.jesus.examen1ertrimestre.activities

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.MenuItem
import androidx.activity.OnBackPressedCallback
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowInsetsControllerCompat
import com.jesus.examen1ertrimestre.R
import com.jesus.examen1ertrimestre.databinding.ActivityDetalleBinding
import com.jesus.examen1ertrimestre.model.EstadoSalud
import com.jesus.examen1ertrimestre.model.Planta
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class PlantaDetalleActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetalleBinding
    private var planta: Planta? = null
    private var estadoSeleccionado: EstadoSalud = EstadoSalud.SALUDABLE

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = getColor(R.color.fondo)
        window.navigationBarColor = getColor(R.color.fondo)

        WindowInsetsControllerCompat(window, window.decorView)
            .isAppearanceLightStatusBars = true

        binding = ActivityDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.detalles_de_planta)

        val actual = intent.getSerializableExtra(
            MainActivity.EXTRA_PLANTA,
            Planta::class.java
        ) ?: return

        planta = actual
        estadoSeleccionado = actual.estadoSalud
        mostrar(actual)

        binding.btnCambiarEstado.setOnClickListener {
            estadoSeleccionado = when (estadoSeleccionado) {
                EstadoSalud.SALUDABLE -> EstadoSalud.NECESITA_ATENCION
                EstadoSalud.NECESITA_ATENCION -> EstadoSalud.SALUDABLE
            }
            mostrar(actual.copy(estadoSalud = estadoSeleccionado))
        }

        binding.btnGuardar.setOnClickListener {
            devolverResultado(actual.copy(estadoSalud = estadoSeleccionado))
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                devolverResultado(actual.copy(estadoSalud = estadoSeleccionado))
            }
        })
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            onBackPressedDispatcher.onBackPressed()
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    private fun mostrar(planta: Planta) {
        binding.tvNombre.text = planta.nombre
        binding.ivImagen.setImageResource(planta.imagen)
        binding.tvUbicacion.text = planta.ubicacion

        binding.tvUltimoRiego.text = getString(
            R.string.ultimo_riego,
            formatearFecha(planta.fechaUltimoRiego),
            planta.horaUltimoRiego
        )

        binding.tvNotas.text = planta.notas

        val saludable = planta.estadoSalud == EstadoSalud.SALUDABLE

        binding.tvEstadoSalud.text = when (planta.estadoSalud) {
            EstadoSalud.SALUDABLE -> getString(R.string.saludable)
            EstadoSalud.NECESITA_ATENCION -> getString(R.string.necesita_atencion)
        }

        binding.tvEstadoSalud.setBackgroundResource(
            if (saludable) R.drawable.bg_status_healthy
            else R.drawable.bg_status_warning
        )

        binding.tvEstadoSalud.setTextColor(
            getColor(
                if (saludable) R.color.exito_texto
                else R.color.aviso_texto
            )
        )

        binding.btnCambiarEstado.text = when (planta.estadoSalud) {
            EstadoSalud.SALUDABLE -> getString(R.string.marcar_necesita_atencion)
            EstadoSalud.NECESITA_ATENCION -> getString(R.string.marcar_saludable)
        }
    }

    private fun devolverResultado(actualizada: Planta) {
        val resultado = Intent().putExtra(MainActivity.EXTRA_PLANTA, actualizada)
        setResult(RESULT_OK, resultado)
        finish()
    }

    private fun formatearFecha(fecha: String): String = try {
        LocalDate.parse(fecha).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
    } catch (e: Exception) {
        fecha
    }
}
