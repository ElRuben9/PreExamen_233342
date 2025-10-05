package com.example.preexamen_233342

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val boton = findViewById<Button>(R.id.btnAgregar)

        boton.setOnClickListener {

            val intent = Intent(this, AgregarContacto::class.java)
            startActivity(intent)
        }
// RecyclerView
        val recycler: RecyclerView = findViewById(R.id.recyclerView)
        val listaContactos = mutableListOf<Contacto>() // lista vacía al inicio
        val adapter = AdaptadorContacto(listaContactos, this)


        recycler.hasFixedSize()
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

    }




}