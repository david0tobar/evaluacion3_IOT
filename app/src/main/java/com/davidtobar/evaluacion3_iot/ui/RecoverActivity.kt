package com.davidtobar.evaluacion3_iot.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.davidtobar.evaluacion3_iot.R
import com.davidtobar.evaluacion3_iot.util.alert
import com.google.firebase.auth.FirebaseAuth
import java.util.UUID

class RecoverActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recover)

        auth = FirebaseAuth.getInstance()

        val txtEmail = findViewById<EditText>(R.id.txtEmailRecuperar)
        val btnRecuperar = findViewById<Button>(R.id.btnRecuperar)

        btnRecuperar.setOnClickListener {
            val email = txtEmail.text.toString()

            if (email.isEmpty()) {
                alert("Ingresa un correo")
                return@setOnClickListener
            }

            auth.fetchSignInMethodsForEmail(email)
                .addOnSuccessListener { result ->
                    val methods = result.signInMethods
                    if (methods.isNullOrEmpty()) {
                        alert("El usuario no existe en Firebase")
                    } else {
                        val nuevaPass = UUID.randomUUID().toString().substring(0, 8)
                        alert("Nueva contraseña generada: $nuevaPass")
                    }
                }
                .addOnFailureListener {
                    alert("Error al validar correo: ${it.localizedMessage}")
                }
        }
    }
}
