package com.example.valdes_dania_androideval1

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
class LoginActivity : AppCompatActivity() {
    private lateinit var preferences: SharedPreferences //para guardar datos

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        this.enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        preferences = getSharedPreferences("UserData", MODE_PRIVATE)

        val usuarioField = findViewById<EditText>(R.id.usuario)
        val contrasenaField = findViewById<EditText>(R.id.contrasena)
        val botonlogin = findViewById<Button>(R.id.BotonLogin)
        val crearCuentaLink = findViewById<TextView>(R.id.CrearCuenta)
        val recuperarLink = findViewById<TextView>(R.id.RecuperarContrasena)

        //boton inicio sesion
        botonlogin.setOnClickListener {
            val usuario = usuarioField.text.toString()
            val contrasena = contrasenaField.text.toString()

            //Validar que no este el campo vacio
            if (usuario.isEmpty() || contrasena.isEmpty())
                Toast.makeText(this, "Por favor no dejar campos vacios", Toast.LENGTH_SHORT).show()
            return@setOnClickListener
        }

        //Datos guardados
        val savedUser = preferences.getString("username", null)
        val savedPass = preferences.getString("password", null)

        if (usuario == savedUser && contrasena == savedPass) {
            Toast.makeText(this, "Inicio de sesion correcto", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Usuario o Contraseña incorrectos, intentelo de nuevo", Toast.LENGTH_SHORT).show()
        }
    }

        //Crear cuenta
    crearCuentaLink.setOnClickListener {
        val intent = Intent(this, RegisterActivity::class.java)
        startActivity(intent)
    }

        //Recuperar contraseña
    recuperarLink.setOnClickListener {
        val intent = Intent(this, RecoverPasswordActivity::class.java)
        startActivity(intent)
    }
}
}