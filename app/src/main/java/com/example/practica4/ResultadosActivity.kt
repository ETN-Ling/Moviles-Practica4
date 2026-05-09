package com.example.practica4

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class ResultadosActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val aciertos = intent.getIntExtra("ACIERTOS", 0)
        val errores = intent.getIntExtra("ERRORES", 0)

        setContent {
            MaterialTheme {
                PantallaResultados(aciertos, errores)
            }
        }
    }
}

@Composable
fun PantallaResultados(aciertos: Int, errores: Int) {
    val context = LocalContext.current

    val colorFondo = Color(0xFFF3E5F5) // Morado clarito
    val colorAciertos = Color(0xFF4CAF50) // Verde
    val colorErrores = Color(0xFFE53935) // Rojo
    val colorBoton = Color(0xFFAB47BC) // Morado fuerte

    val mensajeMotivacional = when (aciertos) {
        7 -> "¡PERFECTO!"
        6 -> "¡MUY BIEN!"
        in 4..5 -> "¡BUEN TRABAJO!"
        else -> "¡SIGUE PRACTICANDO!"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorFondo)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "¡Ronda Terminada!",
            fontSize = 36.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF4A148C),
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "✔️ Aciertos: $aciertos",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorAciertos,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                Text(
                    text = "❌ Errores: $errores",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorErrores
                )
            }
        }

        Text(
            text = mensajeMotivacional,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.DarkGray,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 48.dp)
        )

        Button(
            onClick = {
                val intent = Intent(context, MainActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
                }
                context.startActivity(intent)
            },
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(72.dp),
            colors = ButtonDefaults.buttonColors(containerColor = colorBoton),
            shape = RoundedCornerShape(24.dp)
        ) {
            Text("Volver a jugar.", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
    }
}