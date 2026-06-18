package com.topico_cyd

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MisCitasActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mis_citas)

        findViewById<Button>(R.id.btnVolver).setOnClickListener { finish() }
        findViewById<Button>(R.id.btnNuevaCita).setOnClickListener {
            startActivity(android.content.Intent(this, SolicitarCitaActivity::class.java))
        }
    }
}