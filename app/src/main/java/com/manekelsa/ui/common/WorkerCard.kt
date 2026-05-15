package com.manekelsa.ui.common

import androidx.compose.foundation.background
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.AssistChip
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.manekelsa.model.Worker

@Composable
fun WorkerCard(worker: Worker, onClick: () -> Unit, modifier: Modifier = Modifier) {
    ElevatedCard(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(contentAlignment = Alignment.BottomEnd) {
                WorkerAvatar(worker = worker, modifier = Modifier.size(78.dp))
                Box(
                    modifier = Modifier
                        .size(18.dp)
                        .clip(CircleShape)
                        .background(if (worker.isAvailableToday) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error)
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = worker.fullName.ifBlank { "ಹೆಸರು ಇಲ್ಲ" },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(Icons.Rounded.Star, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
                    Text("%.1f".format(worker.ratingAverage))
                }
                Spacer(Modifier.height(4.dp))
                Text("${worker.skill.kannadaName} • ₹${worker.dailyRate}/ದಿನ", fontWeight = FontWeight.SemiBold)
                if (worker.extraSkillsKannada.isNotBlank()) {
                    Text("ಇನ್ನೂ: ${worker.extraSkillsKannada}", style = MaterialTheme.typography.bodySmall)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.LocationOn, contentDescription = null, modifier = Modifier.size(16.dp))
                    Text("${worker.area} • ${worker.distanceKm} ಕಿ.ಮೀ", style = MaterialTheme.typography.bodyMedium)
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AssistChip(
                        onClick = {},
                        label = { Text(if (worker.isAvailableToday) "ಇಂದು ಲಭ್ಯ" else "ಲಭ್ಯವಿಲ್ಲ") }
                    )
                    AssistChip(
                        onClick = {},
                        leadingIcon = { Icon(Icons.Rounded.Timer, contentDescription = null, modifier = Modifier.size(16.dp)) },
                        label = { Text(worker.travelTimeKannada()) }
                    )
                }
            }
        }
    }
}

@Composable
fun WorkerAvatar(worker: Worker, modifier: Modifier = Modifier) {
    val female = rememberFemaleName(worker.fullName)
    Box(
        modifier = modifier
            .clip(CircleShape)
            .background(if (female) Color(0xFFFFE0E8) else Color(0xFFDFF3EA)),
        contentAlignment = Alignment.Center
    ) {
        if (worker.photoUrl.isNotBlank()) {
            AsyncImage(
                model = worker.photoUrl,
                contentDescription = worker.fullName,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                val skin = if (female) Color(0xFFB8754B) else Color(0xFFC98754)
                val hair = Color(0xFF1F1A17)
                val shirt = when (worker.skill.key) {
                    "electrician" -> Color(0xFFFFC857)
                    "plumbing" -> Color(0xFF4C9AFF)
                    "cleaning" -> Color(0xFF2A9D6F)
                    "gardening" -> Color(0xFF5E8C31)
                    "cooking" -> Color(0xFFE76F51)
                    else -> Color(0xFF7B61FF)
                }

                drawCircle(shirt, radius = w * 0.34f, center = Offset(w * 0.5f, h * 0.86f))
                drawCircle(skin, radius = w * 0.24f, center = Offset(w * 0.5f, h * 0.43f))
                drawCircle(hair, radius = w * 0.25f, center = Offset(w * 0.5f, h * 0.31f))
                drawRect(skin, topLeft = Offset(w * 0.25f, h * 0.32f), size = androidx.compose.ui.geometry.Size(w * 0.5f, h * 0.26f))
                drawCircle(skin, radius = w * 0.24f, center = Offset(w * 0.5f, h * 0.43f))
                drawCircle(Color(0xFF2B211D), radius = w * 0.025f, center = Offset(w * 0.41f, h * 0.42f))
                drawCircle(Color(0xFF2B211D), radius = w * 0.025f, center = Offset(w * 0.59f, h * 0.42f))
                drawCircle(Color(0xFF7A3D2B), radius = w * 0.035f, center = Offset(w * 0.5f, h * 0.53f))
                if (female) {
                    drawCircle(Color(0xFFD62828), radius = w * 0.025f, center = Offset(w * 0.5f, h * 0.36f))
                }
            }
            Icon(
                imageVector = Icons.Rounded.Build,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .size(22.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary)
                    .padding(4.dp)
            )
        }
    }
}

private fun rememberFemaleName(name: String): Boolean {
    val lower = name.lowercase()
    val kannadaFemaleNames = listOf("ಸೀತಾ", "ಗೀತಾ", "ಸುಮಾ", "ಲಕ್ಷ್ಮಿ", "ಸವಿತಾ", "ರಾಧಾ", "ಅನಿತಾ", "ಕವಿತಾ")
    return kannadaFemaleNames.any { name.contains(it) } ||
        lower.endsWith("a") ||
        lower.contains("seeta") ||
        lower.contains("geeta") ||
        lower.contains("suma") ||
        lower.contains("lakshmi") ||
        lower.contains("savita")
}

fun Worker.travelTimeKannada(): String {
    val minutes = (distanceKm * 4).coerceAtLeast(5)
    return if (minutes < 60) "$minutes ನಿಮಿಷ" else "${minutes / 60} ಗಂಟೆ ${minutes % 60} ನಿಮಿಷ"
}
