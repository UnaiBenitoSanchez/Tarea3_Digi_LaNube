package com.example.tarea2_moviles_benitosanchez_unai;

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tarea2_moviles_benitosanchez_unai.ui.theme.Tarea2_Moviles_BenitoSanchez_UnaiTheme

// Clase de datos Mensaje con imagen y descripción completa
data class Mensaje(
    val titulo: String,
    val descCorta: String,
    val descLarga: String,
    val imagenId: Int
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Tarea2_Moviles_BenitoSanchez_UnaiTheme {
                JugadoresScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JugadoresScreen() {
    // Lista de mensajes con información de jugadores de T1
    val mensajes = listOf(
        Mensaje(
            "Doran",
            "Toplaner de T1",
            "Doran es el jugador del carril superior de T1. Se unió al equipo a finales de 2024 y ha demostrado ser un jugador sólido con gran capacidad mecánica. Conocido por su pool de campeones diverso y su habilidad para jugar tanto tanques como carries en la línea superior.",
            R.drawable.doran
        ),
        Mensaje(
            "Oner",
            "Jungla de T1",
            "Oner es el jungler de T1. Campeón mundial en 2023 y 2024, es conocido por su excelente visión del juego y capacidad para coordinar ganks con sus compañeros. Su estilo de juego agresivo complementa perfectamente la filosofía del equipo.",
            R.drawable.oner
        ),
        Mensaje(
            "Faker",
            "Midlaner de T1",
            "Faker, también conocido como 'El Rey Demonio', es considerado el mejor jugador de League of Legends de todos los tiempos. Con 5 campeonatos mundiales y múltiples títulos de la LCK, su legado es incomparable. Su mecánica, visión de juego y liderazgo han definido una era en los esports.",
            R.drawable.faker
        ),
        Mensaje(
            "Gumayusi",
            "ADC de T1",
            "Gumayusi es el ADC de T1. Campeón mundial en 2023 y 2024, destaca por su agresividad en la línea y su capacidad para llevar partidas en las fases tardías. Su química con Keria forma una de las mejores botlanes del mundo.",
            R.drawable.gumayusi
        ),
        Mensaje(
            "Keria",
            "Support de T1",
            "Keria es el support de T1 y campeón mundial en 2023 y 2024. Reconocido por su creatividad y mecánica excepcional, revoluciona constantemente el rol de support con picks innovadores. Su roaming y visión del mapa son elementos clave en el éxito de T1.",
            R.drawable.keria
        )
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "T1 - Jugadores",
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color(0xFFE6002D)
                )
            )
        },
        containerColor = Color.Black
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            itemsIndexed(mensajes) { index, mensaje ->
                JugadorItem(mensaje = mensaje, index = index)

                if (index < mensajes.size - 1) {
                    Divider(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        thickness = 1.dp,
                        color = Color(0xFFE6002D).copy(alpha = 0.4f)
                    )
                }
            }
        }
    }
}

@Composable
fun JugadorItem(mensaje: Mensaje, index: Int) {
    var expandido by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expandido = !expandido }
            .padding(16.dp),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Image(
            painter = painterResource(id = mensaje.imagenId),
            contentDescription = mensaje.titulo,
            modifier = Modifier
                .size(70.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = mensaje.titulo,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))

            AnimatedVisibility(!expandido) {
                Text(
                    text = mensaje.descCorta,
                    color = Color.Yellow,
                    fontSize = 14.sp,
                    overflow = TextOverflow.Ellipsis,
                    // Máximo de líneas visibles al mismo tiempo
                    maxLines = 1
                )
            }

            AnimatedVisibility(expandido) {
                Text(
                    text = mensaje.descLarga,
                    color = Color.Yellow,
                    fontSize = 14.sp,
                    overflow = TextOverflow.Ellipsis
                )
            }

        }

        Icon(
            imageVector = if (expandido) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
            contentDescription = if (expandido) "Contraer" else "Expandir",
            tint = Color(0xFFE6002D),
            modifier = Modifier.size(24.dp)
        )
    }
}