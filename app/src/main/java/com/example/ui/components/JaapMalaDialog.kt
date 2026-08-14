package com.example.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.models.MantraJaap
import com.example.ui.theme.BhaktiPurple
import com.example.ui.theme.BhaktiPurpleDark
import com.example.ui.theme.DivineGold
import com.example.ui.theme.DivineGoldDark
import com.example.ui.theme.DivineGoldLight
import com.example.ui.theme.KesariyaSaffron
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun JaapMalaDialog(
    mantras: List<MantraJaap>,
    selectedMantraIndex: Int,
    currentCount: Int,
    completedRounds: Int,
    onSelectMantra: (Int) -> Unit,
    onCountBead: () -> Unit,
    onReset: () -> Unit,
    onDismiss: () -> Unit
) {
    val activeMantra = mantras.getOrNull(selectedMantraIndex) ?: mantras.first()

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .clip(RoundedCornerShape(24.dp)),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 8.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("📿", fontSize = 24.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "श्री जाप माला (108 मनके)",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = BhaktiPurple
                            )
                            Text(
                                text = "डिजिटल तुलसी माला साधना",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("close_mala_dialog")
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "बंद करें")
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Mantra Chips
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    itemsIndexed(mantras) { index, mantra ->
                        val isSelected = index == selectedMantraIndex
                        FilterChip(
                            selected = isSelected,
                            onClick = { onSelectMantra(index) },
                            label = { Text(mantra.name, fontSize = 12.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BhaktiPurple,
                                selectedLabelColor = Color.White
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Active Mantra Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = BhaktiPurple.copy(alpha = 0.08f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = activeMantra.mantraText,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = BhaktiPurpleDark,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = activeMantra.meaning,
                            fontSize = 11.5.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Circular Mala Canvas with Beads
                Box(
                    modifier = Modifier.size(210.dp),
                    contentAlignment = Alignment.Center
                ) {
                    // Draw the 108 bead ring
                    Canvas(modifier = Modifier.size(200.dp)) {
                        val center = Offset(size.width / 2, size.height / 2)
                        val radius = size.width / 2 - 12.dp.toPx()
                        val totalBeads = 108

                        for (i in 0 until totalBeads) {
                            val angle = Math.toRadians((i.toDouble() / totalBeads * 360.0) - 90.0)
                            val x = (center.x + radius * cos(angle)).toFloat()
                            val y = (center.y + radius * sin(angle)).toFloat()

                            val isPassed = i < currentCount
                            val isCurrent = i == currentCount
                            val isSumeru = i == 0 // Sumeru bead

                            val beadColor = when {
                                isSumeru -> KesariyaSaffron
                                isCurrent -> DivineGold
                                isPassed -> BhaktiPurple
                                else -> Color(0xFFD7CCC8) // Tulsi wood light
                            }

                            val beadRadius = when {
                                isSumeru -> 5.5.dp.toPx()
                                isCurrent -> 4.5.dp.toPx()
                                isPassed -> 3.2.dp.toPx()
                                else -> 2.6.dp.toPx()
                            }

                            drawCircle(
                                color = beadColor,
                                radius = beadRadius,
                                center = Offset(x, y)
                            )
                        }
                    }

                    // Interactive Tap Button in the Center
                    val interactionSource = remember { MutableInteractionSource() }
                    val isPressed by interactionSource.collectIsPressedAsState()
                    val buttonScale by animateFloatAsState(
                        targetValue = if (isPressed) 0.92f else 1f,
                        animationSpec = spring(),
                        label = "malaButtonScale"
                    )

                    Surface(
                        modifier = Modifier
                            .size(130.dp)
                            .scale(buttonScale)
                            .clip(CircleShape)
                            .clickable(
                                interactionSource = interactionSource,
                                indication = null,
                                onClick = onCountBead
                            )
                            .testTag("mala_count_button"),
                        shape = CircleShape,
                        color = BhaktiPurpleDark,
                        shadowElevation = 8.dp
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.radialGradient(
                                        colors = listOf(
                                            BhaktiPurple,
                                            BhaktiPurpleDark
                                        )
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = "$currentCount",
                                    fontSize = 38.sp,
                                    fontWeight = FontWeight.Black,
                                    color = DivineGoldLight
                                )
                                Text(
                                    text = "/ 108",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = Color.White.copy(alpha = 0.8f)
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "स्पर्श करें (Tap)",
                                    fontSize = 10.sp,
                                    color = KesariyaSaffron
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Progress Bar
                LinearProgressIndicator(
                    progress = { currentCount / 108f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = DivineGold,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Stats Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "पूर्ण मालाएं (Rounds)",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "✨ $completedRounds माला (${completedRounds * 108 + currentCount} जाप)",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = KesariyaSaffron
                        )
                    }

                    IconButton(
                        onClick = onReset,
                        modifier = Modifier.testTag("reset_mala_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "रीसेट करें",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = BhaktiPurple)
                ) {
                    Text("साधना पूर्ण करें (Done)", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
