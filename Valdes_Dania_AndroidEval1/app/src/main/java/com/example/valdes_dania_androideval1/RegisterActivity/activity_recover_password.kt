package com.example.valdes_dania_androideval1.RegisterActivity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RecoverPasswordActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recover_password)

        val emailField = findViewById<EditText>(R.id.emailRecuperar)
        val botonRecuperar = findViewById<Button>(R.id.botonRecuperar)
        val botonVolver = findViewById<Button>(R.id.botonVolver)

        // Acción para "Recuperar contraseña"
        botonRecuperar.setOnClickListener {
            val email = emailField.text.toString()

            if (email.isEmpty()) {
                Toast.makeText(this, "Por favor ingresa tu correo", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Simulación de envío de correo
            Toast.makeText(
                this,
                "Si el correo existe, recibirás un enlace para recuperar tu contraseña",
                Toast.LENGTH_LONG
            ).show()

            // Después de "recuperar", volvemos al login
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Acción para volver al login sin hacer nada
        botonVolver.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
