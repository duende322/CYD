package com.topico_cyd

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvError = findViewById<TextView>(R.id.tvError)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            when {
                email == "estudiante@epis.edu.pe" && password == "1234" -> {
                    tvError.visibility = View.GONE
                    // Ir a pantalla estudiante (lo creamos después)
                    startActivity(Intent(this, HomeEstudianteActivity::class.java))
                }
                email == "personal@epis.edu.pe" && password == "1234" -> {
                    tvError.visibility = View.GONE
                    // Ir a pantalla personal (lo creamos después)
                    startActivity(Intent(this, PanelPersonalActivity::class.java))
                }
                else -> {
                    tvError.visibility = View.VISIBLE
                }
            }
        }
    }
}