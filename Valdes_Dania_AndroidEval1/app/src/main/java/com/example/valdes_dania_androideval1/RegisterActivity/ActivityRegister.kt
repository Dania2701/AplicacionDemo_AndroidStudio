package com.example.valdes_dania_androideval1.RegisterActivity

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    private lateinit var preferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        preferences = getSharedPreferences("UserData", MODE_PRIVATE)

        val nombreField = findViewById<EditText>(R.id.nombre)
        val usuarioField = findViewById<EditText>(R.id.usuario)
        val contrasenaField = findViewById<EditText>(R.id.contrasena)
        val botonCrear = findViewById<Button>(R.id.botonCrearCuenta)
        val botonVolver = findViewById<Button>(R.id.botonVolverLogin)

        botonCrear.setOnClickListener {
            val nombre = nombreField.text.toString()
            val usuario = usuarioField.text.toString()
            val contrasena = contrasenaField.text.toString()

            if (nombre.isEmpty() || usuario.isEmpty() || contrasena.isEmpty()) {
                Toast.makeText(this, "Por favor llena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

                // Guardar datos en SharedPreferences
            val editor = preferences.edit()
            editor.putString("username", usuario)
            editor.putString("password", contrasena)
            editor.apply()

            Toast.makeText(this, "Cuenta creada con éxito", Toast.LENGTH_SHORT).show()

                // Volver al login
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

        botonVolver.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}