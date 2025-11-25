package com.davidtobar.evaluacion3_iot.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.davidtobar.evaluacion3_iot.R
import com.davidtobar.evaluacion3_iot.util.alert
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class AgregarNoticiaActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar_noticia)

        val txtTitulo = findViewById<EditText>(R.id.txtTitulo)
        val txtResumen = findViewById<EditText>(R.id.txtResumen)
        val txtContenido = findViewById<EditText>(R.id.txtContenido)
        val btnGuardar = findViewById<Button>(R.id.btnGuardarNoticia)

        btnGuardar.setOnClickListener {
            val titulo = txtTitulo.text.toString()
            val resumen = txtResumen.text.toString()
            val contenido = txtContenido.text.toString()
            val user = FirebaseAuth.getInstance().currentUser

            if (titulo.isEmpty() || resumen.isEmpty() || contenido.isEmpty()) {
                alert("Completa todos los campos")
                return@setOnClickListener
            }

            val data = hashMapOf(
                "titulo" to titulo,
                "resumen" to resumen,
                "contenido" to contenido,
                "autor" to (user?.displayName ?: user?.email ?: "Anónimo"),
                "fecha" to com.google.firebase.Timestamp.now()
            )

            db.collection("noticias")
                .add(data)
                .addOnSuccessListener {
                    alert("Noticia agregada correctamente")
                    finish()
                }
                .addOnFailureListener {
                    alert("Error al agregar noticia: ${it.localizedMessage}")
                }
        }
    }
}
