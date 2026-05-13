package com.ansisociety.app.ui.gad7

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.ansisociety.app.ui.nav.NavRoutes
import com.ansisociety.app.ui.theme.*

private val gad7Questions = listOf(
    "Sentirse nervioso, ansioso o muy alterado",
    "No poder detener o controlar la preocupación",
    "Preocuparse demasiado por cosas diferentes",
    "Dificultad para relajarse",
    "Estar tan inquieto que es difícil quedarse quieto",
    "Molestarse o irritarse con facilidad",
    "Sentir miedo, como si algo horrible pudiera suceder"
)

private val gad7Options = listOf(
    "De nada",
    "Varios días",
    "Más de la mitad de los días",
    "Casi todos los días"
)

@Composable
fun Gad7Screen(navController: NavController) {

    val answers         = remember { mutableStateListOf(*Array(gad7Questions.size) { -1 }) }
    val currentQuestion = remember { mutableIntStateOf(0) }
    val progress        = (currentQuestion.intValue + 1).toFloat() / gad7Questions.size

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {

        // ── Top bar ──
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalAlignment     = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector        = Icons.Outlined.ArrowBack,
                    contentDescription = "Regresar",
                    tint               = MaterialTheme.colorScheme.primary
                )
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text  = "TEST GAD-7",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text  = "TEST DE EVALUACIÓN EMOCIONAL",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                )
            }
            Text(
                text  = "${currentQuestion.intValue + 1} / ${gad7Questions.size}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }

        // ── Barra de progreso ──
        LinearProgressIndicator(
            progress   = { progress },
            modifier   = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .height(6.dp),
            color      = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant,
        )

        Spacer(modifier = Modifier.height(24.dp))

        // ── Contenido ──
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // ── Instrucción ──
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape    = RoundedCornerShape(14.dp),
                colors   = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Text(
                    text      = "Responde con honestidad cómo te has sentido durante las últimas 2 semanas. Este resultado es orientativo y no sustituye una evaluación profesional.",
                    style     = MaterialTheme.typography.bodyMedium,
                    color     = MaterialTheme.colorScheme.primary,
                    modifier  = Modifier.padding(16.dp)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // ── Número y pregunta ──
            Text(
                text  = "${currentQuestion.intValue + 1}",
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
            )

            Text(
                text  = gad7Questions[currentQuestion.intValue],
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(8.dp))

            // ── Opciones ──
            gad7Options.forEachIndexed { index, option ->
                val isSelected = answers[currentQuestion.intValue] == index

                Card(
                    modifier  = Modifier.fillMaxWidth(),
                    shape     = RoundedCornerShape(14.dp),
                    colors    = CardDefaults.cardColors(
                        containerColor = if (isSelected)
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.surfaceVariant
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                    onClick   = { answers[currentQuestion.intValue] = index }
                ) {
                    Row(
                        modifier              = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 16.dp),
                        verticalAlignment     = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text  = option,
                            style = MaterialTheme.typography.bodyLarge,
                            color = if (isSelected)
                                MaterialTheme.colorScheme.onPrimary
                            else
                                MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        RadioButton(
                            selected = isSelected,
                            onClick  = { answers[currentQuestion.intValue] = index },
                            colors   = RadioButtonDefaults.colors(
                                selectedColor   = MaterialTheme.colorScheme.onPrimary,
                                unselectedColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }

        // ── Botones de navegación ──
        Row(
            modifier              = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (currentQuestion.intValue > 0) {
                OutlinedButton(
                    onClick  = { currentQuestion.intValue-- },
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text  = "Anterior",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }

            Button(
                onClick = {
                    if (currentQuestion.intValue < gad7Questions.size - 1) {
                        currentQuestion.intValue++
                    } else {
                        navController.navigate(NavRoutes.Gad7Result.route)
                    }
                },
                enabled  = answers[currentQuestion.intValue] != -1,
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp),
                shape  = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor         = MaterialTheme.colorScheme.primary,
                    disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Text(
                    text  = if (currentQuestion.intValue < gad7Questions.size - 1)
                        "Siguiente"
                    else
                        "Ver resultado",
                    style = MaterialTheme.typography.labelLarge,
                    color = if (answers[currentQuestion.intValue] != -1)
                        MaterialTheme.colorScheme.onPrimary
                    else
                        MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Gad7ScreenPreview() {
    AnsisocietyTheme {
        Gad7Screen(navController = rememberNavController())
    }
}