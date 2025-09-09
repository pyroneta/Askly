package com.example.askly_prototype

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.ComponentActivity

class SeleccionJugadoresActivity : ComponentActivity() {

    private lateinit var layoutNombres: LinearLayout
    private val editTextList = mutableListOf<EditText>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.question_players) // Asegúrate de que este archivo XML exista

        val spinner = findViewById<Spinner>(R.id.spinnerCantidadJugadores)
        layoutNombres = findViewById(R.id.layoutNombres)
        val botonContinuar = findViewById<Button>(R.id.buttonContinuar)

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>, view: View?, position: Int, id: Long
            ) {
                val cantidad = parent.getItemAtPosition(position).toString().toInt()
                generarCamposNombre(cantidad)
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        botonContinuar.setOnClickListener {
            val nombres = editTextList.map { it.text.toString().trim() }.filter { it.isNotEmpty() }

            if (nombres.size < 3) {
                Toast.makeText(this, "Debe ingresar al menos 3 nombres", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, MainActivity::class.java)
            intent.putStringArrayListExtra("nombresJugadores", ArrayList(nombres))
            startActivity(intent)
        }
    }

    private fun generarCamposNombre(cantidad: Int) {
        layoutNombres.removeAllViews()
        editTextList.clear()

        for (i in 1..cantidad) {
            val editText = EditText(this)
            editText.hint = "Nombre del jugador $i"
            layoutNombres.addView(editText)
            editTextList.add(editText)
        }
    }
}

