package com.jesus.examen1ertrimestre.provider

import androidx.annotation.DrawableRes
import com.jesus.examen1ertrimestre.R

object ImagenesPlanta {

    private val imagenes = mapOf(
        "planta_ficus" to R.drawable.planta_ficus,
        "planta_monstera" to R.drawable.planta_monstera,
        "planta_sansevieria" to R.drawable.planta_sansevieria,
        "planta_pothos" to R.drawable.planta_pothos,
        "planta_cactus" to R.drawable.planta_cactus
    )

    @DrawableRes
    fun imagenDrawable(nombre: String): Int =
        imagenes[nombre] ?: R.drawable.ic_plant
}
