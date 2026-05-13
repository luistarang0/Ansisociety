package com.ansisociety.app.ui.gad7

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.TrendingDown
import androidx.compose.material.icons.outlined.TrendingFlat
import androidx.compose.material.icons.outlined.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.ansisociety.app.ui.theme.*

private data class Gad7HistoryItem(
    val date:  String,
    val score: Int,
    val label: String,
    val trend: String  // "up", "down", "flat"
)

private val sampleHistory = listOf(
    Gad7HistoryItem("12 Jul 2025", 14, "Ansiedad moderada",  "up"),
    Gad7HistoryItem("05 Jul 2025", 10, "Ansiedad leve",      "down"),
    Gad7HistoryItem("28 Jun 2025", 12, "Ansiedad leve",      "flat"),
    Gad7HistoryItem("20 Jun 2025",  7, "Ansiedad mínima",    "down"),
    Gad7HistoryItem("10 Jun 2025", 16, "Ansiedad moderada",  "up"),
)

@Composable
fun Gad7HistoryScreen(navController: NavController) {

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
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector        = Icons.Outlined.ArrowBack,
                    contentDescription = "Regresar",
                    tint               = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text  = "Historial GAD-7",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }

        // ── Lista ──
        LazyColumn(
            modifier            = Modifier.fillMaxSize(),
            contentPadding      = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(sampleHistory) { item ->
                Gad7HistoryCard(item)
            }
        }
    }
}

@Composable
private fun Gad7HistoryCard(item: Gad7HistoryItem) {

    val trendIcon = when (item.trend) {
        "up"   -> Icons.Outlined.TrendingUp
        "down" -> Icons.Outlined.TrendingDown
        else   -> Icons.Outlined.TrendingFlat
    }
    val trendColor = when (item.trend) {
        "up"   -> Color(0xFFE53935)
        "down" -> Color(0xFF43A047)
        else   -> Color(0xFFFFB300)
    }

    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(16.dp),
        colors    = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier              = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment     = Alignment.CenterVertically
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text  = item.date,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text  = item.label,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Row(
                verticalAlignment     = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector        = trendIcon,
                    contentDescription = null,
                    tint               = trendColor,
                    modifier           = Modifier.size(20.dp)
                )
                Text(
                    text  = "${item.score} pts",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Gad7HistoryScreenPreview() {
    AnsisocietyTheme {
        Gad7HistoryScreen(navController = rememberNavController())
    }
}