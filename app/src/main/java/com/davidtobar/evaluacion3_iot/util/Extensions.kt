package com.davidtobar.evaluacion3_iot.util

import android.content.Context
import androidx.appcompat.app.AlertDialog

fun Context.alert(mensaje: String, titulo: String = "Información") {
    AlertDialog.Builder(this)
        .setTitle(titulo)
        .setMessage(mensaje)
        .setPositiveButton("Aceptar", null)
        .show()
}
