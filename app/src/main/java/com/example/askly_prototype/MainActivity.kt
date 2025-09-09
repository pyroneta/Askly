package com.example.askly_prototype

import android.content.Intent
import android.graphics.PointF
import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.tooling.preview.Preview
import com.example.askly_prototype.ui.theme.AsklyprototypeTheme
import kotlin.math.exp
import kotlin.math.pow
import kotlin.math.sqrt

class MainActivity : ComponentActivity() {
    private lateinit var triangleView: TriangleView
    private lateinit var pregunta: TextView
    private lateinit var respuesta1: TextView
    private lateinit var respuesta2: TextView
    private lateinit var respuesta3: TextView
    private lateinit var ownerAndTarget: TextView


    private var players: MutableList<Jugador> = mutableListOf()
    private var ownerIndex = 0
    private var targetIndex = 0

    data class Pregunta(
        val id: Int,
        val pregunta: String,
        val respuesta1: String,
        val respuesta2: String,
        val respuesta3: String
    )

    private var preguntas: List<Pregunta> = PreguntaRepository.preguntas.take(9)
    private var preguntaIndex = 0
    private var actual: Pregunta? = null
    private var tapCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val nombresJugadores = intent.getStringArrayListExtra("nombresJugadores")
        if (nombresJugadores == null || nombresJugadores.size < 3) {
            finish()
            return
        }

        val coloresBase = listOf(Color.Red, Color.Blue, Color.Green, Color.Magenta, Color.Cyan, Color.Yellow)
        players.clear()
        for ((index, nombre) in nombresJugadores.withIndex()) {
            val color = coloresBase[index % coloresBase.size].toArgb()
            players.add(Jugador(color, nombre))
        }

        triangleView = findViewById(R.id.triangleView)
        pregunta = findViewById(R.id.pregunta)
        respuesta1 = findViewById(R.id.respuesta1)
        respuesta2 = findViewById(R.id.respuesta2)
        respuesta3 = findViewById(R.id.respuesta3)
        ownerAndTarget = findViewById(R.id.ownerAndTarget)


        actual = preguntas.firstOrNull()
        actualizarPreguntaUI()

        triangleView.setOnTapListener(object : TriangleView.OnTapListener {
            override fun onTap() {
                tapCount++

                // Control de rondas: cada jugador pone su punto personal primero
                if (tapCount % players.size == 0) {
                    ownerIndex = (ownerIndex + 1) % players.size
                    targetIndex = ownerIndex  // Primero predice a sí mismo
                } else {
                    targetIndex = (targetIndex + 1) % players.size
                    if (targetIndex == ownerIndex) {
                        targetIndex = (targetIndex + 1) % players.size
                    }
                }


                val owner = players[ownerIndex]
                val target = players[targetIndex]

                triangleView.owner = owner.name
                triangleView.target = target.name
                triangleView.ownerColor = owner.color
                triangleView.targetColor = target.color
                triangleView.idPregunta = tapCount / players.size

                ownerAndTarget.text = if (owner.name != target.name) {
                    "${owner.name}; adivina dónde ${target.name} colocaría su pin"
                } else {
                    "${owner.name} coloca tu pin!"
                }

                if (tapCount % players.size == 0) {
                    preguntaIndex++
                    if (preguntaIndex >= preguntas.size) {
                        calcularPuntajes()
                        val intent = Intent(this@MainActivity, ResultadosActivity::class.java)
                        intent.putParcelableArrayListExtra("jugadores", ArrayList(players))
                        startActivity(intent)
                        finish()
                        return
                    } else {
                        actual = preguntas[preguntaIndex]
                        actualizarPreguntaUI()
                    }
                }
            }
        })
    }

    private fun calcularPuntajes() {
        println("DEBUG_PUNTAJE -- INICIANDO CÁLCULO DE PUNTAJES")

        for (jugador in players) {
            jugador.resetScore() // Asegúrate de tener este método en tu clase Jugador

            val ownerPoints = triangleView.clickPoints.filter { it.owner == jugador.name }
            val selfPoint = ownerPoints.find { it.target == jugador.name }?.point
            if (selfPoint == null) {
                println("DEBUG_PUNTAJE -- ${jugador.name} no colocó su propio punto. No se puede calcular su referencia.")
                continue
            }

            println("DEBUG_PUNTAJE -- ${jugador.name} colocó su punto personal en (${selfPoint.x}, ${selfPoint.y})")

            for (otro in players) {
                if (otro.name == jugador.name) continue

                val puntoPredicho = ownerPoints.find { it.target == otro.name }?.point
                val puntoReal = triangleView.clickPoints.find { it.owner == otro.name && it.target == otro.name }?.point

                if (puntoPredicho == null || puntoReal == null) {
                    println("DEBUG_PUNTAJE -- Falta punto predicho o real para ${jugador.name} sobre ${otro.name}")
                    continue
                }

                val distancia = distanceBetween(puntoPredicho, puntoReal)
                val puntos = 100 * exp(-distancia / 30)

                println("DEBUG_PUNTAJE -- ${jugador.name} predijo a ${otro.name}. Distancia: $distancia, puntos: $puntos")

                jugador.addScore(puntos)
            }

            println("DEBUG_PUNTAJE -- Puntaje total de ${jugador.name}: ${jugador.getScore()}")
        }

        println("DEBUG_PUNTAJE -- FIN DE CÁLCULO DE PUNTAJES")
    }


    private fun distanceBetween(a: PointF, b: PointF): Double {
        return sqrt((a.x - b.x).toDouble().pow(2) + (a.y - b.y).toDouble().pow(2))
    }

    private fun actualizarPreguntaUI() {
        pregunta.text = actual?.pregunta
        respuesta1.text = actual?.respuesta1
        respuesta2.text = actual?.respuesta2
        respuesta3.text = actual?.respuesta3
    }
}

@Composable
fun Greeting(version: String, date: String, modifier: Modifier = Modifier) {
    Text(
        text = "Askly first test build. Version $version! Dated $date",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AsklyprototypeTheme {
        Greeting("0.1", "3/7/25")
    }
}
