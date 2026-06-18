package com.topico_cyd

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class PanelPersonalActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_panel_personal)

        findViewById<LinearLayout>(R.id.navSolicitudes).setOnClickListener {
            Toast.makeText(this, "Próximamente: Solicitudes", Toast.LENGTH_SHORT).show()
        }
        findViewById<LinearLayout>(R.id.navAvisos).setOnClickListener {
            Toast.makeText(this, "Próximamente: Avisos", Toast.LENGTH_SHORT).show()
        }
        findViewById<LinearLayout>(R.id.navPerfil).setOnClickListener {
            Toast.makeText(this, "Próximamente: Perfil", Toast.LENGTH_SHORT).show()
        }
    }
}