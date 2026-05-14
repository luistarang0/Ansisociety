package com.ansisociety.app.ui.media

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.PlayCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.ansisociety.app.ui.nav.NavRoutes
import com.ansisociety.app.ui.theme.*

// ── Modelos ──
private enum class MediaCategory(val label: String, val emoji: String) {
    ALL("Todos", "✨"),
    AUDIO("Audio", "🎵"),
    VIDEO("Video", "▶️"),
    MEDITATION("Meditación", "🧘")
}

private enum class MediaType { AUDIO, VIDEO, MEDITATION }

private data class MediaItem(
    val id:          Int,
    val title:       String,
    val description: String,
    val duration:    String,
    val type:        MediaType,
    val tag:         String  = "",
    val emoji:       String  = ""
)

private val mediaItems = listOf(
    // Audio
    MediaItem(1, "Lluvia suave para dormir",       "Sonidos de naturaleza para relajar el sistema nervioso", "45 min", MediaType.AUDIO, emoji = "🎵"),
    MediaItem(2, "Bosque al amanecer",             "Pájaros y brisa matutina para iniciar el día con calma",  "30 min", MediaType.AUDIO, emoji = "🎵"),
    MediaItem(3, "Océano en calma",                "Olas del mar para liberar tensión acumulada",             "60 min", MediaType.AUDIO, emoji = "🎵"),
    // Meditación
    MediaItem(4, "Atención plena — Principiantes", "Introducción al mindfulness para reducir pensamientos intrusivos", "10 min", MediaType.MEDITATION, emoji = "🧘"),
    MediaItem(5, "Respiración consciente",         "Ancla tu atención en la respiración para salir del modo ansiedad", "7 min",  MediaType.MEDITATION, emoji = "🧘"),
    MediaItem(6, "Escaneo corporal",               "Recorre tu cuerpo para liberar tensión muscular acumulada",         "12 min", MediaType.MEDITATION, emoji = "🧘"),
    MediaItem(7, "Visualización positiva",         "Construye imágenes mentales que generen calma y seguridad",        "15 min", MediaType.MEDITATION, emoji = "🧘"),
    // Video
    MediaItem(8,  "Respiración 4–7–8",               "Técnica visual de respiración paso a paso",                   "8 min",  MediaType.VIDEO, tag = "TÉCNICA"),
    MediaItem(9,  "Relajación muscular progresiva",   "Tensiona y suelta grupos musculares para liberar estrés",     "15 min", MediaType.VIDEO, tag = "EJERCICIO"),
    MediaItem(10, "Naturaleza en 4K — Paisajes calmantes", "Paisajes naturales para un descanso visual profundo",  "20 min", MediaType.VIDEO, tag = "RELAJACIÓN"),
)

@Composable
fun MediaScreen(navController: NavController) {

    var selectedCategory by remember { mutableStateOf(MediaCategory.ALL) }

    val filteredItems = when (selectedCategory) {
        MediaCategory.ALL        -> mediaItems
        MediaCategory.AUDIO      -> mediaItems.filter { it.type == MediaType.AUDIO }
        MediaCategory.VIDEO      -> mediaItems.filter { it.type == MediaType.VIDEO }
        MediaCategory.MEDITATION -> mediaItems.filter { it.type == MediaType.MEDITATION }
    }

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
                    text  = "Recursos de apoyo",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.size(48.dp))
        }

        // ── Subtítulo ──
        Text(
            text     = "Audios, videos y meditaciones guiadas seleccionadas para acompañarte en momentos difíciles.",
            style    = MaterialTheme.typography.bodyMedium,
            color    = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ── Filtros ──
        LazyRow(
            contentPadding        = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(MediaCategory.entries) { category ->
                val isSelected = selectedCategory == category
                FilterChip(
                    selected = isSelected,
                    onClick  = { selectedCategory = category },
                    label    = {
                        Text(
                            text  = "${category.emoji} ${category.label}",
                            style = MaterialTheme.typography.labelLarge
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor     = MaterialTheme.colorScheme.onPrimary,
                        containerColor         = MaterialTheme.colorScheme.surfaceVariant,
                        labelColor             = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ── Contenido ──
        LazyColumn(
            contentPadding      = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {

            // Sección Audio
            if (filteredItems.any { it.type == MediaType.AUDIO }) {
                item {
                    MediaSectionHeader(
                        emoji    = "🎵",
                        title    = "Música relajante",
                        subtitle = "${filteredItems.count { it.type == MediaType.AUDIO }} pistas",
                        body     = "Sonidos de naturaleza y ambientes calmantes para reducir el estrés y la ansiedad."
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        filteredItems.filter { it.type == MediaType.AUDIO }.forEach { item ->
                            AudioItemCard(
                                item    = item,
                                onClick = { navController.navigate(NavRoutes.VideoPlayer.route) }
                            )
                        }
                    }
                }
            }

            // Sección Meditación
            if (filteredItems.any { it.type == MediaType.MEDITATION }) {
                item {
                    MediaSectionHeader(
                        emoji    = "🧘",
                        title    = "Meditación guiada",
                        subtitle = "${filteredItems.count { it.type == MediaType.MEDITATION }} sesiones",
                        body     = "Prácticas de mindfulness y relajación guiadas por especialistas en salud mental."
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        filteredItems.filter { it.type == MediaType.MEDITATION }.forEach { item ->
                            AudioItemCard(
                                item    = item,
                                onClick = { navController.navigate(NavRoutes.Breathing.route) }
                            )
                        }
                    }
                }
            }

            // Sección Video Ejercicios
            if (filteredItems.any { it.type == MediaType.VIDEO && it.tag != "RELAJACIÓN" }) {
                item {
                    MediaSectionHeader(
                        emoji    = "▶️",
                        title    = "Ejercicios en video",
                        subtitle = "${filteredItems.count { it.type == MediaType.VIDEO && it.tag != "RELAJACIÓN" }} videos",
                        body     = "Técnicas visuales de respiración y relajación con guía paso a paso."
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        filteredItems
                            .filter { it.type == MediaType.VIDEO && it.tag != "RELAJACIÓN" }
                            .forEach { item ->
                                VideoItemCard(
                                    item    = item,
                                    onClick = { navController.navigate(NavRoutes.VideoPlayer.route) }
                                )
                            }
                    }
                }
            }

            // Sección Videos Relajantes
            if (filteredItems.any { it.type == MediaType.VIDEO && it.tag == "RELAJACIÓN" }) {
                item {
                    MediaSectionHeader(
                        emoji    = "🎬",
                        title    = "Videos relajantes",
                        subtitle = "${filteredItems.count { it.type == MediaType.VIDEO && it.tag == "RELAJACIÓN" }} video",
                        body     = "Paisajes naturales y escenas tranquilas para un descanso visual profundo."
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        filteredItems
                            .filter { it.type == MediaType.VIDEO && it.tag == "RELAJACIÓN" }
                            .forEach { item ->
                                VideoItemCard(
                                    item    = item,
                                    onClick = { navController.navigate(NavRoutes.VideoPlayer.route) }
                                )
                            }
                    }

                    // Tip
                    Spacer(modifier = Modifier.height(12.dp))
                    Card(
                        modifier  = Modifier.fillMaxWidth(),
                        shape     = RoundedCornerShape(12.dp),
                        colors    = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment     = Alignment.Top
                        ) {
                            Text(text = "💡", style = MaterialTheme.typography.bodyMedium)
                            Text(
                                text  = "Tip: Ver naturaleza en video durante 10 minutos puede reducir el cortisol (hormona del estrés) de forma significativa.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

// ─────────────────────────────────────────
// Componentes internos
// ─────────────────────────────────────────

@Composable
private fun MediaSectionHeader(
    emoji:    String,
    title:    String,
    subtitle: String,
    body:     String
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(
            verticalAlignment     = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = emoji, style = MaterialTheme.typography.titleMedium)
            Text(
                text  = title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
            ) {
                Text(
                    text     = subtitle,
                    style    = MaterialTheme.typography.labelMedium,
                    color    = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
        Text(
            text  = body,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun AudioItemCard(
    item:    MediaItem,
    onClick: () -> Unit
) {
    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(14.dp),
        colors    = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        onClick   = onClick
    ) {
        Row(
            modifier              = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment     = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Botón play
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector        = Icons.Outlined.PlayCircle,
                    contentDescription = "Reproducir",
                    tint               = MaterialTheme.colorScheme.onPrimary,
                    modifier           = Modifier.size(26.dp)
                )
            }

            // Info
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text     = item.title,
                    style    = MaterialTheme.typography.titleMedium,
                    color    = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text     = item.description,
                    style    = MaterialTheme.typography.bodyMedium,
                    color    = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Duración
            Text(
                text  = item.duration,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun VideoItemCard(
    item:    MediaItem,
    onClick: () -> Unit
) {
    val gradientColors = when (item.tag) {
        "TÉCNICA"    -> listOf(Color(0xFF1A5276), Color(0xFF2E86C1))
        "EJERCICIO"  -> listOf(Color(0xFF1E8449), Color(0xFF27AE60))
        "RELAJACIÓN" -> listOf(Color(0xFF0D5C6E), Color(0xFF1ABC9C))
        else         -> listOf(Color(0xFF0D5C6E), Color(0xFF5EE8D0))
    }

    Card(
        modifier  = Modifier
            .fillMaxWidth()
            .height(160.dp),
        shape     = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        onClick   = onClick
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(gradientColors))
        ) {
            // Tag
            if (item.tag.isNotEmpty()) {
                Surface(
                    modifier = Modifier
                        .padding(12.dp)
                        .align(Alignment.TopStart),
                    shape = RoundedCornerShape(6.dp),
                    color = Color.White.copy(alpha = 0.2f)
                ) {
                    Text(
                        text     = item.tag,
                        style    = MaterialTheme.typography.labelMedium,
                        color    = Color.White,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            // Play button central
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.25f))
                    .align(Alignment.Center),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector        = Icons.Outlined.PlayCircle,
                    contentDescription = "Reproducir",
                    tint               = Color.White,
                    modifier           = Modifier.size(36.dp)
                )
            }

            // Título + duración abajo
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomStart)
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.Bottom
            ) {
                Text(
                    text     = item.title,
                    style    = MaterialTheme.typography.titleMedium,
                    color    = Color.White,
                    modifier = Modifier.weight(1f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = Color.Black.copy(alpha = 0.4f)
                ) {
                    Text(
                        text     = item.duration,
                        style    = MaterialTheme.typography.labelMedium,
                        color    = Color.White,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MediaScreenPreview() {
    AnsisocietyTheme {
        MediaScreen(navController = rememberNavController())
    }
}