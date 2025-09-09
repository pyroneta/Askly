package com.example.askly_prototype

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity

class HomeScreenActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.homescreen)

        val btnCrearPregunta = findViewById<Button>(R.id.btnCrearPregunta)
        val btnCrearPartida = findViewById<Button>(R.id.btnCrearPartida)

        btnCrearPregunta.setOnClickListener {
            val intent = Intent(this, QuestionCreateActivity::class.java)
            startActivity(intent)
        }

        btnCrearPartida.setOnClickListener {
            val intent = Intent(this, SeleccionJugadoresActivity::class.java)
            startActivity(intent)
        }
    }
}
