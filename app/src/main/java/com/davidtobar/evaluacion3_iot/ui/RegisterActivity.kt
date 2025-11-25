package com.davidtobar.evaluacion3_iot.ui

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.davidtobar.evaluacion3_iot.R
import com.davidtobar.evaluacion3_iot.util.alert
import com.google.firebase.auth.FirebaseAuth

class RegisterActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        auth = FirebaseAuth.getInstance()

        val txtEmail = findViewById<EditText>(R.id.txtEmailRegistro)
        val txtPass = findViewById<EditText>(R.id.txtPassRegistro)
        val btnRegistrar = findViewById<Button>(R.id.btnRegistrar)

        btnRegistrar.setOnClickListener {
            val email = txtEmail.text.toString()
            val pass = txtPass.text.toString()

            if (email.isEmpty() || pass.isEmpty()) {
                alert("Debes completar todos los campos")
                return@setOnClickListener
            }

            auth.createUserWithEmailAndPassword(email, pass)
                .addOnSuccessListener {
                    alert("Usuario registrado correctamente")
                    finish()
                }
                .addOnFailureListener {
                    alert("Error al registrar: ${it.localizedMessage}")
                }
        }
    }
}
