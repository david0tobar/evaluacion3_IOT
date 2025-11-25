package com.davidtobar.evaluacion3_iot.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.davidtobar.evaluacion3_iot.R
import com.davidtobar.evaluacion3_iot.adapter.NoticiasAdapter
import com.davidtobar.evaluacion3_iot.model.Noticia
import com.davidtobar.evaluacion3_iot.util.alert
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query

class HomeActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()
    private val noticias = arrayListOf<Noticia>()
    private lateinit var adapter: NoticiasAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val recycler = findViewById<RecyclerView>(R.id.recyclerNoticias)
        val fabAgregar = findViewById<FloatingActionButton>(R.id.fabAgregar)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        adapter = NoticiasAdapter(noticias) { noticia ->
            val i = Intent(this, VerNoticiaActivity::class.java)
            i.putExtra("id", noticia.id)
            startActivity(i)
        }

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        fabAgregar.setOnClickListener {
            startActivity(Intent(this, AgregarNoticiaActivity::class.java))
        }

        btnLogout.setOnClickListener {
            FirebaseAuth.getInstance().signOut()
            alert("Sesión cerrada")
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        cargarNoticias()
    }

    private fun cargarNoticias() {
        db.collection("noticias")
            .orderBy("fecha", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, e ->
                if (e != null) {
                    alert("Error al cargar noticias: ${e.localizedMessage}")
                    return@addSnapshotListener
                }

                noticias.clear()

                snapshot?.forEach { doc ->
                    noticias.add(
                        Noticia(
                            id = doc.id,
                            titulo = doc.getString("titulo") ?: "",
                            resumen = doc.getString("resumen") ?: "",
                            contenido = doc.getString("contenido") ?: "",
                            autor = doc.getString("autor") ?: "",
                            fecha = doc.getTimestamp("fecha")
                        )
                    )
                }
                adapter.notifyDataSetChanged()
            }
    }
}
