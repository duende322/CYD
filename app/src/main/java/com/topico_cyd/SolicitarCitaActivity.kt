package com.topico_cyd

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class SolicitarCitaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_solicitar_cita)

        val spinnerTipo = findViewById<Spinner>(R.id.spinnerTipo)
        val etMotivo = findViewById<EditText>(R.id.etMotivo)
        val btnEnviar = findViewById<Button>(R.id.btnEnviar)
        val btnCancelar = findViewById<Button>(R.id.btnCancelar)
        val tvConfirmacion = findViewById<TextView>(R.id.tvConfirmacion)

        val tipos = arrayOf("Consulta", "Curación", "Orientación")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, tipos)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerTipo.adapter = adapter

        btnEnviar.setOnClickListener {
            val motivo = etMotivo.text.toString().trim()
            if (motivo.isEmpty()) {
                etMotivo.error = "Escribe el motivo de tu cita"
                return@setOnClickListener
            }
            tvConfirmacion.visibility = android.view.View.VISIBLE
            tvConfirmacion.text = "✅ Cita solicitada correctamente. Estado: PENDIENTE"
            btnEnviar.isEnabled = false
        }

        btnCancelar.setOnClickListener { finish() }
    }
}