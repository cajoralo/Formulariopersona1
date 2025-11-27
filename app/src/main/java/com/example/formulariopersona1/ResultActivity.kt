package com.example.formulariopersona1

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        val nombre = intent.getStringExtra("nombre")
        val apellido = intent.getStringExtra("apellido")
        val fecha = intent.getStringExtra("fecha")

        tvResultado.text = """
            Los datos se han enviado correctamente ✔️
            Nombre: $nombre
            Apellido: $apellido
            Fecha de nacimiento: $fecha
        """.trimIndent()
    }
}

