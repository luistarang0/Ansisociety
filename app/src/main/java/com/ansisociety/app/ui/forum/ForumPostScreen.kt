package com.ansisociety.app.ui.forum

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.ModeComment
import androidx.compose.material.icons.outlined.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.ansisociety.app.ui.theme.*

private data class ForumPost(
    val id:        Int,
    val author:    String,
    val initial:   String,
    val topic:     String,
    val date:      String,
    val title:     String,
    val body:      String,
    val likes:     Int,
    val comments:  Int,
    val anonymous: Boolean = false
)

private val samplePosts = listOf(
    ForumPost(
        id       = 1,
        author   = "Diego Fabela",
        initial  = "D",
        topic    = "Escuela",
        date     = "19/4/2026",
        title    = "¿Es una prueba?",
        body     = "Esto es una prueba",
        likes    = 0,
        comments = 0
    ),
    ForumPost(
        id       = 2,
        author   = "Daniela Coral",
        initial  = "d",
        topic    = "Escuela",
        date     = "19/4/2026",
        title    = "No funciona",
        body     = "Parece que algo no está bien con la plataforma.",
        likes    = 0,
        comments = 0
    ),
)

@Composable
fun ForumPostScreen(navController: NavController) {

    var postTitle     by remember { mutableStateOf("") }
    var postBody      by remember { mutableStateOf("") }
    var isAnonymous   by remember { mutableStateOf(true) }
    val charCount     = postBody.length
    val maxChars      = 800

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
                    text  = "Escuela",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text  = "CONVERSACIONES EN ESCUELA",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.size(48.dp))
        }

        LazyColumn(
            contentPadding      = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // ── Formulario nueva publicación ──
            item {
                Card(
                    modifier  = Modifier.fillMaxWidth(),
                    shape     = RoundedCornerShape(20.dp),
                    colors    = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        // Header formulario
                        Row(
                            modifier              = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment     = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text  = "NUEVA PUBLICACIÓN",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text  = "Comparte con la comunidad",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                            }
                            Button(
                                onClick  = { /* publicar */ },
                                shape    = RoundedCornerShape(12.dp),
                                colors   = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary
                                ),
                                contentPadding = PaddingValues(
                                    horizontal = 16.dp, vertical = 8.dp
                                )
                            ) {
                                Text(
                                    text  = "Publicar →",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                        }

                        // Tema seleccionado
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                        ) {
                            Row(
                                modifier = Modifier.padding(
                                    horizontal = 12.dp, vertical = 6.dp
                                ),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment     = Alignment.CenterVertically
                            ) {
                                Text(text = "📌", style = MaterialTheme.typography.bodyMedium)
                                Text(
                                    text = "Tema: ",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text  = "Escuela",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text  = "— cambia el tema en el menú",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        // Checkbox anónimo
                        Row(
                            verticalAlignment     = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Checkbox(
                                checked         = isAnonymous,
                                onCheckedChange = { isAnonymous = it },
                                colors          = CheckboxDefaults.colors(
                                    checkedColor = MaterialTheme.colorScheme.primary
                                )
                            )
                            Text(
                                text  = "Publicar como anónimo",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Text(
                                text  = "— tu nombre no será visible",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        // Campo título
                        OutlinedTextField(
                            value         = postTitle,
                            onValueChange = { postTitle = it },
                            placeholder   = {
                                Text(
                                    text  = "Título (ej. ¿Cómo manejan los ataques de pánico?)",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            },
                            modifier      = Modifier.fillMaxWidth(),
                            shape         = RoundedCornerShape(12.dp),
                            singleLine    = true
                        )

                        Text(
                            text  = "Un buen título ayuda a que más personas encuentren tu publicación.",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        // Campo cuerpo
                        OutlinedTextField(
                            value         = postBody,
                            onValueChange = { if (it.length <= maxChars) postBody = it },
                            placeholder   = {
                                Text(
                                    text  = "Escribe tu mensaje aquí... Cuéntanos qué sientes, qué estás viviendo o qué pregunta tienes para la comunidad.",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            },
                            modifier      = Modifier
                                .fillMaxWidth()
                                .height(140.dp),
                            shape         = RoundedCornerShape(12.dp)
                        )

                        // Footer formulario
                        Row(
                            modifier              = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment     = Alignment.CenterVertically
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                verticalAlignment     = Alignment.CenterVertically
                            ) {
                                Text(text = "🤝", style = MaterialTheme.typography.bodyMedium)
                                Text(
                                    text  = "Sé amable, auténtico y respetuoso.",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                text  = "$charCount / $maxChars",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (charCount > maxChars * 0.9)
                                    MaterialTheme.colorScheme.error
                                else
                                    MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // ── Encabezado lista publicaciones ──
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text  = "CONVERSACIONES EN ESCUELA",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text  = "${samplePosts.size} publicaciones",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            // ── Posts ──
            items(samplePosts.size) { index ->
                ForumPostCard(post = samplePosts[index])
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun ForumPostCard(post: ForumPost) {

    var liked    by remember { mutableStateOf(false) }
    var likeCount by remember { mutableIntStateOf(post.likes) }

    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(16.dp),
        colors    = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            // ── Autor + acciones ──
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment     = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Avatar
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text  = post.initial.uppercase(),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                    Column {
                        Text(
                            text  = if (post.anonymous) "Anónimo" else post.author,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                            verticalAlignment     = Alignment.CenterVertically
                        ) {
                            Text(text = "🏠", style = MaterialTheme.typography.labelMedium)
                            Text(
                                text  = "${post.topic} • ${post.date}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Like + comentario
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    // Like
                    Surface(
                        shape  = RoundedCornerShape(20.dp),
                        color  = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                        onClick = {
                            liked = !liked
                            likeCount = if (liked) likeCount + 1 else likeCount - 1
                        }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment     = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = if (liked) Icons.Outlined.Favorite
                                else Icons.Outlined.FavoriteBorder,
                                contentDescription = "Like",
                                tint     = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text  = "$likeCount",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }

                    // Comentarios
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment     = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector        = Icons.Outlined.ModeComment,
                                contentDescription = "Comentarios",
                                tint               = MaterialTheme.colorScheme.primary,
                                modifier           = Modifier.size(16.dp)
                            )
                            Text(
                                text  = "${post.comments}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            // ── Título y cuerpo ──
            Text(
                text  = post.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text  = post.body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ForumPostScreenPreview() {
    AnsisocietyTheme {
        ForumPostScreen(navController = rememberNavController())
    }
}