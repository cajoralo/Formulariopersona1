package com.example.formulariopersona1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.DatePicker
import android.widget.EditText

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etApellido = findViewById<EditText>(R.id.etApellido)
        val datePicker = findViewById<DatePicker>(R.id.datePicker)
        val btnEnviar = findViewById<Button>(R.id.btnEnviar)

        btnEnviar.setOnClickListener {
            val nombre = etNombre.text.toString()
            val apellido = etApellido.text.toString()

            val dia = datePicker.dayOfMonth
            val mes = datePicker.month + 1
            val año = datePicker.year
            val fecha = "$dia/$mes/$año"

            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("nombre", nombre)
            intent.putExtra("apellido", apellido)
            intent.putExtra("fecha", fecha)

            startActivity(intent)
        }
    }
}
