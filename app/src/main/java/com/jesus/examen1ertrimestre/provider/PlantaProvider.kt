package com.jesus.examen1ertrimestre.provider

import com.jesus.examen1ertrimestre.model.EstadoSalud
import com.jesus.examen1ertrimestre.model.Planta

class PlantaProvider {
    companion object {
        fun cargarLista(): MutableList<Planta> = plantasDeEjemplo().toMutableList()

        private fun plantasDeEjemplo(): List<Planta> = listOf(
            Planta(
                id = "ejemplo-ficus",
                nombre = "Ficus",
                ubicacion = "Recibidor",
                notas = "Evitar corrientes de aire frío.",
                fechaUltimoRiego = "2026-11-29",
                horaUltimoRiego = "08:45",
                estadoSalud = EstadoSalud.SALUDABLE,
                imagen = ImagenesPlanta.imagenDrawable("planta_ficus")
            ),
            Planta(
                id = "ejemplo-monstera",
                nombre = "Monstera",
                ubicacion = "Salón",
                notas = "Regar cuando la tierra esté seca al tacto.",
                fechaUltimoRiego = "2026-11-28",
                horaUltimoRiego = "09:30",
                estadoSalud = EstadoSalud.SALUDABLE,
                imagen = ImagenesPlanta.imagenDrawable("planta_monstera")
            ),
            Planta(
                id = "ejemplo-sansevieria",
                nombre = "Sansevieria",
                ubicacion = "Dormitorio",
                notas = "Riego escaso, tolera bien la sombra.",
                fechaUltimoRiego = "2026-11-26",
                horaUltimoRiego = "18:15",
                estadoSalud = EstadoSalud.SALUDABLE,
                imagen = ImagenesPlanta.imagenDrawable("planta_sansevieria")
            ),
            Planta(
                id = "ejemplo-pothos",
                nombre = "Pothos",
                ubicacion = "Balcón",
                notas = "Hojas amarillas: revisar drenaje y luz.",
                fechaUltimoRiego = "2026-11-22",
                horaUltimoRiego = "10:00",
                estadoSalud = EstadoSalud.NECESITA_ATENCION,
                imagen = ImagenesPlanta.imagenDrawable("planta_pothos")
            ),
            Planta(
                id = "ejemplo-cactus",
                nombre = "Cactus",
                ubicacion = "Estantería",
                notas = "Muy poca agua en invierno.",
                fechaUltimoRiego = "2026-11-27",
                horaUltimoRiego = "12:00",
                estadoSalud = EstadoSalud.SALUDABLE,
                imagen = ImagenesPlanta.imagenDrawable("planta_cactus")
            )
        )
    }
}


