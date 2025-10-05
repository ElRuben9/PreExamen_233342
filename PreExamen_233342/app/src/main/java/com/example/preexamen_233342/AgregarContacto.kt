package com.example.preexamen_233342

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class AgregarContacto: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.formulario)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etApellido = findViewById<EditText>(R.id.etApellido)
        val etFecha = findViewById<EditText>(R.id.etFecha)
        val etNumero = findViewById<EditText>(R.id.etNumero)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)

        btnGuardar.setOnClickListener {
            val intent = Intent()
            intent.putExtra("nombre", etNombre.text.toString())
            intent.putExtra("apellido", etApellido.text.toString())
            intent.putExtra("fecha", etFecha.text.toString())
            intent.putExtra("numero", etNumero.text.toString())
            setResult(Activity.RESULT_OK, intent)
            finish()
        }
    }
}