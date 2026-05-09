package com.example.practica4

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class PracticaActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val nivelSeleccionado = intent.getStringExtra("NIVEL_SELECCIONADO") ?: "FACIL"

        setContent {
            MaterialTheme {
                PantallaJuego(nivelSeleccionado)
            }
        }
    }
}

@Composable
fun PantallaJuego(nivel: String) {
    val context = LocalContext.current

    var aciertos by remember { mutableStateOf(0) }
    var errores by remember { mutableStateOf(0) }
    var numeroPregunta by remember { mutableStateOf(1) }

    var factor1 by remember { mutableStateOf(generarFactor(nivel)) }
    var factor2 by remember { mutableStateOf((1..10).random()) }
    var respuestaUsuario by remember { mutableStateOf("") }

    var mensajeFeedback by remember { mutableStateOf("") }
    var colorFeedback by remember { mutableStateOf(Color.Transparent) }
    var preguntaResuelta by remember { mutableStateOf(false) }

    val colorFondo = Color(0xFFFFF9C4) // Amarillo clarito
    val colorBotonComprobar = Color(0xFF81C784) // Verde
    val colorBotonSiguiente = Color(0xFF4FC3F7) // Azul

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorFondo)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Pregunta $numeroPregunta de 7",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.DarkGray,
            modifier = Modifier.padding(top = 16.dp, bottom = 32.dp)
        )

        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp)
        ) {
            Text(
                text = "$factor1  x  $factor2",
                fontSize = 64.sp,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp)
            )
        }

        OutlinedTextField(
            value = respuestaUsuario,
            onValueChange = { respuestaUsuario = it },
            label = { Text("Escribe tu respuesta aquí") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            enabled = !preguntaResuelta,
            textStyle = LocalTextStyle.current.copy(fontSize = 24.sp, textAlign = TextAlign.Center),
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .padding(bottom = 16.dp),
            shape = RoundedCornerShape(16.dp)
        )

        if (mensajeFeedback.isNotEmpty()) {
            Text(
                text = mensajeFeedback,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = colorFeedback,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                if (!preguntaResuelta) {
                    val respuestaInt = respuestaUsuario.toIntOrNull()
                    if (respuestaInt != null) {
                        if (respuestaInt == (factor1 * factor2)) {
                            aciertos++
                            mensajeFeedback = "¡Correcto!"
                            colorFeedback = Color(0xFF2E7D32) // Verde fuerte
                        } else {
                            errores++
                            mensajeFeedback = "Incorrecto... Era ${factor1 * factor2}"
                            colorFeedback = Color(0xFFC62828) // Rojo fuerte
                        }
                        preguntaResuelta = true
                    } else {
                        mensajeFeedback = "Por favor, escribe un número."
                        colorFeedback = Color.DarkGray
                    }
                } else {
                    if (numeroPregunta < 7) {
                        numeroPregunta++
                        factor1 = generarFactor(nivel)
                        factor2 = (1..10).random()
                        respuestaUsuario = ""
                        mensajeFeedback = ""
                        preguntaResuelta = false
                    } else {
                        val intentFinal = Intent(context, ResultadosActivity::class.java).apply {
                            putExtra("ACIERTOS", aciertos)
                            putExtra("ERRORES", errores)
                        }
                        context.startActivity(intentFinal)
                        (context as Activity).finish()
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp)
                .padding(bottom = 16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (!preguntaResuelta) colorBotonComprobar else colorBotonSiguiente
            ),
            shape = RoundedCornerShape(24.dp)
        ) {
            Text(
                text = if (!preguntaResuelta) "Comprobar" else "Siguiente",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

fun generarFactor(nivel: String): Int {
    return when (nivel) {
        "FACIL" -> (1..3).random()
        "MEDIO" -> (4..6).random()
        "DIFICIL" -> (7..10).random()
        else -> (1..3).random()
    }
}