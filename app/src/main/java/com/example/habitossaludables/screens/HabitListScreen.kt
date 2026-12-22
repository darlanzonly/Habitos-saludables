package com.example.habitossaludables.screens
import android.widget.Toast
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.habitossaludables.Habito
import com.example.habitossaludables.R
import com.example.habitossaludables.sampledata.SampleData
import com.example.habitossaludables.ui.theme.HabitosSaludablesTheme
import androidx.compose.runtime.livedata.observeAsState


@Composable
fun HabitListScreen(navController: NavHostController) {
   val savedStateHandle = navController.currentBackStackEntry?.savedStateHandle
    if (savedStateHandle != null) {
        val context = LocalContext.current
        val result by savedStateHandle.getLiveData<String>("key_result").observeAsState()
        result.let {
            LaunchedEffect(it) {
                if (it != null)
                    Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            }
        }
    }

    HabitosSaludablesTheme() {
        Scaffold() { paddingValues ->
            VistaListaHabitos(SampleData.habitSample, paddingValues, navController)
        }
    }
}

@Composable
fun VistaListaHabitos(habitos: List<Habito>, paddingValues: PaddingValues,
                      navController: NavHostController) {
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        LazyColumn(
            modifier = Modifier
                .weight(1f) // Ocupa el espacio disponible excepto lo que necesita IrAcercaDe
                .padding(16.dp)
        ) {
            items(habitos) { habito ->
                VistaHabito(habito, onClick = {
                    navController.navigate("details/${habito.id}")
                })
            }
        }
        IrAcercaDe(navController = navController)
    }
}

@Composable
fun VistaHabito(habito: Habito, onClick: () -> Unit) {
    Row(modifier = Modifier.padding(all = 8.dp).clickable(onClick = onClick)) {
        Image(
            painter = painterResource(id = R.drawable.estilo_de_vida),
            contentDescription = "Icono estilo de vida",
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .border(1.5.dp, MaterialTheme.colorScheme.primary, CircleShape)
        )
        Spacer(modifier = Modifier.width(8.dp))
        var isExpanded by remember { mutableStateOf(false) }
        val surfaceColor by animateColorAsState(
            if (isExpanded) MaterialTheme.colorScheme.primary else
                MaterialTheme.colorScheme.surface,
            label = "AnimacionDeColor",
        )
        Column(modifier = Modifier.clickable { isExpanded = !isExpanded }) {
            Text(
                text = habito.titulo,
                color = MaterialTheme.colorScheme.secondary,
                style = MaterialTheme.typography.titleSmall
            )
            Spacer(modifier = Modifier.width(4.dp))
            Surface(
                shape = MaterialTheme.shapes.medium,
                shadowElevation = 1.dp,
                color = surfaceColor,
                modifier = Modifier
                    .animateContentSize()
                    .padding(1.dp)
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


@Composable
fun IrAcercaDe(navController: NavHostController){
    Button(onClick = { navController.navigate("about") }) {
        Text("Acerca de")
    }
}