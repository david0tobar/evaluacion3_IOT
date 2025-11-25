package com.davidtobar.evaluacion3_iot.ui

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.davidtobar.evaluacion3_iot.R
import com.davidtobar.evaluacion3_iot.util.alert
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var googleClient: GoogleSignInClient

    private val RC_SIGN_IN = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()

        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(getString(R.string.default_web_client_id))
            .requestEmail()
            .build()

        googleClient = GoogleSignIn.getClient(this, gso)

        val btnGoogle = findViewById<Button>(R.id.btnLoginGoogle)
        val txtIrRegistro = findViewById<TextView>(R.id.txtIrRegistro)
        val txtIrRecuperar = findViewById<TextView>(R.id.txtIrRecuperar)

        btnGoogle.setOnClickListener {
            val intent = googleClient.signInIntent
            startActivityForResult(intent, RC_SIGN_IN)
        }

        txtIrRegistro.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        txtIrRecuperar.setOnClickListener {
            startActivity(Intent(this, RecoverActivity::class.java))
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == RC_SIGN_IN) {
            val task = GoogleSignIn.getSignedInAccountFromIntent(data)
            try {
                val account = task.result
                val credential = GoogleAuthProvider.getCredential(account.idToken, null)

                auth.signInWithCredential(credential)
                    .addOnSuccessListener {
                        startActivity(Intent(this, HomeActivity::class.java))
                        finish()
                    }
                    .addOnFailureListener {
                        alert("Error al iniciar sesión con Google: ${it.localizedMessage}")
                    }

            } catch (e: Exception) {
                Log.e("LoginActivity", "Google SignIn error", e)
                alert("No se pudo completar el inicio de sesión.")
            }
        }
    }
}
