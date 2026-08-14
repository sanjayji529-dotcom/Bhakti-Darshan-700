package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.ui.theme.BhaktiPurple
import com.example.ui.theme.BhaktiPurpleDark
import com.example.ui.theme.DivineGold
import com.example.ui.theme.DivineGoldLight
import com.example.ui.theme.KesariyaSaffron
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun VirtualPujaSheet(
    isDiyaLit: Boolean,
    isFlowerShowerActive: Boolean,
    isAartiSpeaking: Boolean,
    onToggleDiya: () -> Unit,
    onRingBell: () -> Unit,
    onOfferFlowers: () -> Unit,
    onPlayAartiAudio: () -> Unit,
    onDismiss: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "aarti_rotation")
    val aartiAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 5000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "aartiAngle"
    )

    val diyaFlicker by infiniteTransition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 400, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "diyaFlicker"
    )

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.96f)
                .clip(RoundedCornerShape(24.dp)),
            color = BhaktiPurpleDark,
            tonalElevation = 12.dp
        ) {
            Box(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Title Bar
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🪔", fontSize = 22.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = "दैनिक दिव्य दर्शन व आरती",
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = DivineGoldLight
                                )
                                Text(
                                    text = "प्रभु के चरणों में नित्य वंदना",
                                    fontSize = 11.5.sp,
                                    color = Color.White.copy(alpha = 0.75f)
                                )
                            }
                        }
                        IconButton(
                            onClick = onDismiss,
                            modifier = Modifier.testTag("close_puja_dialog")
                        ) {
                            Icon(
                                Icons.Default.Close,
                                contentDescription = "बंद करें",
                                tint = Color.White
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Mandir Frame / Sanctum
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(260.dp),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.Black)
                    ) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            // Krishna Hero Image
                            Image(
                                painter = painterResource(id = R.drawable.hero_krishna),
                                contentDescription = "श्री कृष्ण दर्शन",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )

                            // Divine Glow Vignette
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.radialGradient(
                                            colors = listOf(
                                                Color.Transparent,
                                                BhaktiPurpleDark.copy(alpha = 0.65f)
                                            )
                                        )
                                    )
                            )

                            // Circular rotating Aarti Thali simulation around center
                            if (isDiyaLit) {
                                val radiusPx = 80.0
                                val rad = Math.toRadians(aartiAngle.toDouble())
                                val offsetX = (radiusPx * cos(rad)).roundToInt()
                                val offsetY = (radiusPx * sin(rad)).roundToInt()

                                Box(
                                    modifier = Modifier
                                        .offset { IntOffset(offsetX, offsetY) }
                                        .size(46.dp)
                                        .scale(diyaFlicker)
                                        .clip(CircleShape)
                                        .background(
                                            Brush.radialGradient(
                                                colors = listOf(
                                                    Color(0xFFFFEB3B),
                                                    KesariyaSaffron.copy(alpha = 0.8f),
                                                    Color.Transparent
                                                )
                                            )
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("🪔", fontSize = 22.sp)
                                }
                            }

                            // Flower shower overlay inside mandir
                            FlowerShowerEffect(isActive = isFlowerShowerActive)
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Devotional Action Buttons Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        // Diya Button
                        DevotionalToolButton(
                            icon = if (isDiyaLit) "🪔" else "🕯️",
                            label = if (isDiyaLit) "दीप प्रज्वलित" else "दीप जलाएं",
                            active = isDiyaLit,
                            onClick = onToggleDiya,
                            testTag = "diya_toggle_button"
                        )

                        // Bell Button
                        DevotionalToolButton(
                            icon = "🔔",
                            label = "घंटी बजाएं",
                            active = false,
                            onClick = onRingBell,
                            testTag = "temple_bell_button"
                        )

                        // Flower Shower Button
                        DevotionalToolButton(
                            icon = "🌸",
                            label = "पुष्प वर्षा",
                            active = isFlowerShowerActive,
                            onClick = onOfferFlowers,
                            testTag = "flower_shower_button"
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Aarti Audio Recitation Card
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = BhaktiPurple)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "आरती कुंजबिहारी की",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Text(
                                    text = "श्री गिरिधर कृष्ण मुरारी की पावन आरती",
                                    fontSize = 11.5.sp,
                                    color = DivineGoldLight
                                )
                            }

                            Button(
                                onClick = onPlayAartiAudio,
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (isAartiSpeaking) KesariyaSaffron else DivineGold,
                                    contentColor = if (isAartiSpeaking) Color.White else BhaktiPurpleDark
                                ),
                                modifier = Modifier.testTag("play_aarti_audio_btn")
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = if (isAartiSpeaking) Icons.Default.Stop else Icons.Default.PlayArrow,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = if (isAartiSpeaking) "रोकें" else "आरती सुनें",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DevotionalToolButton(
    icon: String,
    label: String,
    active: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        color = if (active) KesariyaSaffron.copy(alpha = 0.35f) else Color.White.copy(alpha = 0.1f),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = icon, fontSize = 24.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = if (active) DivineGoldLight else Color.White
            )
        }
    }
}
