package com.example.askly_prototype

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import android.widget.TextView

class ResultadosActivity : ComponentActivity() {

    private lateinit var btnVolverMenu: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.resultados_ronta)

        btnVolverMenu = findViewById(R.id.btnVolverMenu)

        btnVolverMenu.setOnClickListener {
            val intent = Intent(this, HomeScreenActivity::class.java) // ← redirige a HomeScreen.kt
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        val jugadores = intent.getParcelableArrayListExtra<Jugador>("jugadores") ?: emptyList()
        val resultados = findViewById<TextView>(R.id.tvResultados)

        val ordenados = jugadores.sortedByDescending { it.score }
        val resultadoTexto = buildString {
            append("Puestos finales:\n\n")
            ordenados.forEachIndexed { index, jugador ->
                append("${index + 1}. ${jugador.name} - ${"%.2f".format(jugador.score)} pts\n")
            }
        }

        resultados.text = resultadoTexto
    }
}
