package com.example.askly_prototype

object PreguntaRepository {
    val preguntas: MutableList<MainActivity.Pregunta> = mutableListOf(
        MainActivity.Pregunta(
            0,
            "¿Qué hacer cuando te sientes estresado?",
            "Respirar profundamente",
            "Salir a caminar",
            "Hablar con alguien"
        ),
        MainActivity.Pregunta(
            1,
            "¿Cómo mejorar tu productividad?",
            "Hacer una lista de tareas",
            "Eliminar distracciones",
            "Tomar descansos regulares"
        ),
        MainActivity.Pregunta(
            2,
            "¿Qué hacer en un día libre?",
            "Ver una película",
            "Leer un libro",
            "Visitar a amigos"
        ),
        MainActivity.Pregunta(
            3,
            "¿Cómo ahorrar dinero?",
            "Reducir gastos innecesarios",
            "Hacer un presupuesto",
            "Buscar ofertas"
        ),

       )
}
