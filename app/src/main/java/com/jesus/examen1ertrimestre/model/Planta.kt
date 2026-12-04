package com.jesus.examen1ertrimestre.model

import androidx.annotation.DrawableRes
import java.io.Serializable

data class Planta(
    val id: String,
    val nombre: String,
    val ubicacion: String,
    val notas: String,
    val fechaUltimoRiego: String,
    val horaUltimoRiego: String,
    val estadoSalud: EstadoSalud,
    @DrawableRes val imagen: Int
) : Serializable
