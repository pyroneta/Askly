package com.example.askly_prototype

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity

class QuestionCreateActivity : ComponentActivity() {

    private lateinit var preguntaInput: EditText
    private lateinit var respuesta1Input: EditText
    private lateinit var respuesta2Input: EditText
    private lateinit var respuesta3Input: EditText
    private lateinit var btnGuardar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.question_create)

        // Acceder directamente por ID
        preguntaInput = findViewById(R.id.editPregunta)
        respuesta1Input = findViewById(R.id.editRespuesta1)
        respuesta2Input = findViewById(R.id.editRespuesta2)
        respuesta3Input = findViewById(R.id.editRespuesta3)
        btnGuardar = findViewById(R.id.btnGuardar)

        btnGuardar.setOnClickListener {
            val preguntaTexto = preguntaInput.text.toString().trim()
            val r1 = respuesta1Input.text.toString().trim()
            val r2 = respuesta2Input.text.toString().trim()
            val r3 = respuesta3Input.text.toString().trim()

            if (preguntaTexto.isNotEmpty() && r1.isNotEmpty() && r2.isNotEmpty() && r3.isNotEmpty()) {
                val nueva = MainActivity.Pregunta(
                    id = PreguntaRepository.preguntas.size,
                    pregunta = preguntaTexto,
                    respuesta1 = r1,
                    respuesta2 = r2,
                    respuesta3 = r3
                )

                PreguntaRepository.preguntas.add(nueva)
                Toast.makeText(this, "Pregunta guardada", Toast.LENGTH_SHORT).show()
                finish() // Cierra esta pantalla y regresa a la anterior
            } else {
                Toast.makeText(this, "Por favor llena todos los campos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
