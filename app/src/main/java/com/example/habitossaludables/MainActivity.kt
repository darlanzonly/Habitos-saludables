package com.example.habitossaludables

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.habitossaludables.ui.theme.HabitosSaludablesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VistaHabito(
                Habito(
                    titulo = "Comer saludable",
                    descripcion = "Objetivo de comer saludable todos los días de la semana"))
        }
    }
}

data class Habito (val titulo: String, val descripcion: String,)

@Composable
fun VistaHabito(habito: Habito) {
    Row(modifier = Modifier.padding(8.dp)) {
        Image(
            painter = painterResource(id = R.drawable.estilo_de_vida),
            contentDescription = "Icono hábito saludable",
            modifier = Modifier.size(45.dp)
                .clip(CircleShape)
                .border(width = 2.dp, color = MaterialTheme.colorScheme.secondary, shape = CircleShape
            )
        )
        Spacer(modifier = Modifier.width(12.dp))
        var isExpanded by remember { mutableStateOf(false) }
        val surfaceColor by animateColorAsState(
            if (isExpanded) MaterialTheme.colorScheme.primary else
            MaterialTheme.colorScheme.surface, label = "Animación de color"
        )
        Column(modifier = Modifier.clickable(onClick = { isExpanded = !isExpanded })) {

            Text(
                text = habito.titulo,
                color = MaterialTheme.colorScheme.secondary,
                style = MaterialTheme.typography.titleSmall
            )
            Spacer(modifier = Modifier.height(3.dp))
            Surface(
                shape = MaterialTheme.shapes.medium,
                shadowElevation = 1.dp,
                color = surfaceColor,
                modifier = Modifier.animateContentSize().padding(1.dp)
            ) {
                Text(
                    text = habito.descripcion,
                    modifier = Modifier.padding(4.dp),
                    maxLines = if (isExpanded) Int.MAX_VALUE else 1,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Preview(
    name = "Tema oscuro",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true)
@Preview(
    name = "Tema claro",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    showBackground = true)

@Composable
fun VistaHabitoPreview() {
    HabitosSaludablesTheme() {
        VistaHabito(
            Habito(
                titulo = "Comer saludable",
                descripcion = "Objetivo de comer saludable todos los días de la semana"
            )
        )
    }
}