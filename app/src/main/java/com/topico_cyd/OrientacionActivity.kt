package com.topico_cyd

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class OrientacionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_orientacion)

        findViewById<Button>(R.id.btnVolver).setOnClickListener { finish() }
    }
}