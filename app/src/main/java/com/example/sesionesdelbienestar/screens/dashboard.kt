package com.example.sesionesdelbienestar.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

// Modelo de datos para las tarjetas del dashboard
data class WellnessSession(
    val title: String,
    val description: String,
    val icon: ImageVector
)

// Datos de ejemplo
val sampleSessions = listOf(
    WellnessSession("Meditación Guiada", "Relaja tu mente y encuentra la calma.", Icons.Default.SelfImprovement),
    WellnessSession("Ejercicios de Respiración", "Controla el estrés con técnicas de respiración.", Icons.Default.Spa),
    WellnessSession("Diario de Gratitud", "Registra tus pensamientos positivos del día.", Icons.Default.Book),
    WellnessSession("Rutina de Estiramiento", "Mejora tu flexibilidad y libera tensiones.", Icons.Default.AccessibilityNew),
    WellnessSession("Música Relajante", "Escucha sonidos que calman el alma.", Icons.Default.MusicNote)
)


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tu Espacio de Bienestar") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    "Bienvenido de nuevo",
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
            items(sampleSessions) { session ->
                WellnessCard(session = session)
            }
        }
    }
}

@Composable
fun WellnessCard(session: WellnessSession) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                imageVector = session.icon,
                contentDescription = null,
                modifier = Modifier.size(40.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Column {
                Text(text = session.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(text = session.description, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
