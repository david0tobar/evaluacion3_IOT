package com.davidtobar.evaluacion3_iot.model

import com.google.firebase.Timestamp

data class Noticia(
    val id: String = "",
    val titulo: String = "",
    val resumen: String = "",
    val contenido: String = "",
    val autor: String = "",
    val fecha: Timestamp? = null
)
