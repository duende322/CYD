package com.topico_cyd

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HomeEstudianteActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home_estudiante)

        val btnSolicitarCita = findViewById<Button>(R.id.btnSolicitarCita)
        val btnHorarios = findViewById<Button>(R.id.btnHorarios)
        val btnMisCitas = findViewById<Button>(R.id.btnMisCitas)
        val btnOrientacion = findViewById<Button>(R.id.btnOrientacion)

        btnSolicitarCita.setOnClickListener {
            startActivity(Intent(this, SolicitarCitaActivity::class.java))
        }

        btnHorarios.setOnClickListener {
            startActivity(Intent(this, HorariosActivity::class.java))
        }

        btnMisCitas.setOnClickListener {
            startActivity(Intent(this, MisCitasActivity::class.java))
        }

        btnOrientacion.setOnClickListener {
            startActivity(Intent(this, OrientacionActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.navCitas).setOnClickListener {
            startActivity(Intent(this, MisCitasActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.navSalud).setOnClickListener {
            startActivity(Intent(this, OrientacionActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.navPerfil).setOnClickListener {
            Toast.makeText(this, "Próximamente: Perfil", Toast.LENGTH_SHORT).show()
        }
    }
}