package com.davidtobar.evaluacion3_iot.ui

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.davidtobar.evaluacion3_iot.R
import com.davidtobar.evaluacion3_iot.util.alert
import com.google.firebase.firestore.FirebaseFirestore

class VerNoticiaActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ver_noticia)

        val id = intent.getStringExtra("id")

        if (id == null) {
            alert("No se recibió la noticia")
            finish()
            return
        }

        val txtTituloDetalle = findViewById<TextView>(R.id.txtTituloDetalle)
        val txtAutorDetalle = findViewById<TextView>(R.id.txtAutorDetalle)
        val txtResumenDetalle = findViewById<TextView>(R.id.txtResumenDetalle)
        val txtContenidoDetalle = findViewById<TextView>(R.id.txtContenidoDetalle)

        db.collection("noticias").document(id)
            .get()
            .addOnSuccessListener { doc ->
                txtTituloDetalle.text = doc.getString("titulo")
                txtAutorDetalle.text = doc.getString("autor")
                txtResumenDetalle.text = doc.getString("resumen")
                txtContenidoDetalle.text = doc.getString("contenido")
            }
            .addOnFailureListener {
                alert("Error al cargar noticia: ${it.localizedMessage}")
            }
    }
}
