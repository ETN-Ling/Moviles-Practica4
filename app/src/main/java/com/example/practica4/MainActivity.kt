package com.example.practica4

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                PantallaInicio()
            }
        }
    }
}

@Composable
fun PantallaInicio() {
    val context = LocalContext.current
    var nivelSeleccionado by remember { mutableStateOf("") }

    val colorFondo = Color(0xFFE0F7FA) // Cyan clarito
    val colorBotonFacil = Color(0xFFAED581) // Verde
    val colorBotonMedio = Color(0xFFFFD54F) // Amarillo
    val colorBotonDificil = Color(0xFFFF8A65) // Naranja
    val colorBotonIniciar = Color(0xFF64B5F6) // Azul

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorFondo)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "¡A Multiplicar!",
            fontSize = 40.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF00695C),
            modifier = Modifier.padding(bottom = 48.dp)
        )

        Text(
            text = "Elige la dificultad:",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.DarkGray,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            BotonDificultad(
                texto = "Fácil",
                color = colorBotonFacil,
                seleccionado = nivelSeleccionado == "FACIL"
            ) { nivelSeleccionado = "FACIL" }

            BotonDificultad(
                texto = "Medio",
                color = colorBotonMedio,
                seleccionado = nivelSeleccionado == "MEDIO"
            ) { nivelSeleccionado = "MEDIO" }

            BotonDificultad(
                texto = "Difícil",
                color = colorBotonDificil,
                seleccionado = nivelSeleccionado == "DIFICIL"
            ) { nivelSeleccionado = "DIFICIL" }
        }

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            onClick = {
                // INTENT
                val intent = Intent(context, PracticaActivity::class.java).apply {
                    putExtra("NIVEL_SELECCIONADO", nivelSeleccionado)
                }
                context.startActivity(intent)
            },
            enabled = nivelSeleccionado.isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(72.dp),
            colors = ButtonDefaults.buttonColors(containerColor = colorBotonIniciar),
            shape = RoundedCornerShape(24.dp)
        ) {
            Text("¡Iniciar!", fontSize = 26.sp, fontWeight = FontWeight.Bold)
        }
        if (nivelSeleccionado.isEmpty()) {
            Text(
                text = "Toca un botón de arriba para comenzar",
                color = Color.Gray,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(top = 16.dp)
            )
        }
    }
}

@Composable
fun BotonDificultad(texto: String, color: Color, seleccionado: Boolean, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (seleccionado) color else color.copy(alpha = 0.4f),
            contentColor = Color.Black
        ),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.height(64.dp)
    ) {
        Text(
            text = texto,
            fontSize = 18.sp,
            fontWeight = if (seleccionado) FontWeight.ExtraBold else FontWeight.Normal
        )
    }
}