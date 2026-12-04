package com.jesus.examen1ertrimestre.adapter

import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.jesus.examen1ertrimestre.R
import com.jesus.examen1ertrimestre.databinding.ItemViewBinding
import com.jesus.examen1ertrimestre.model.EstadoSalud
import com.jesus.examen1ertrimestre.model.Planta
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class PlantaViewHolder(private val binding: ItemViewBinding) : ViewHolder(binding.root) {

    fun render(planta: Planta, onClickListener: (Planta) -> Unit) {
        val context = binding.root.context
        binding.tvNombre.text = planta.nombre
        binding.tvUbicacion.text = planta.ubicacion
        binding.tvUltimoRiego.text =
            context.getString(
                R.string.ultimo_riego,
                formatearFecha(planta.fechaUltimoRiego),
                planta.horaUltimoRiego
            )

        val saludable = planta.estadoSalud == EstadoSalud.SALUDABLE
        binding.tvEstadoSalud.text = when (planta.estadoSalud) {
            EstadoSalud.SALUDABLE -> context.getString(R.string.saludable)
            EstadoSalud.NECESITA_ATENCION -> context.getString(R.string.necesita_atencion)
        }
        binding.tvEstadoSalud.setBackgroundResource(
            if (saludable) R.drawable.bg_status_healthy else R.drawable.bg_status_warning
        )
        binding.tvEstadoSalud.setTextColor(
            context.getColor(if (saludable) R.color.exito_texto else R.color.aviso_texto)
        )
        binding.ivImagen.setImageResource(planta.imagen)
        binding.root.setOnClickListener {
            onClickListener(planta)
        }
    }

    private fun formatearFecha(fecha: String): String = try {
        LocalDate.parse(fecha).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
    } catch (e: Exception) {
        fecha
    }
}
