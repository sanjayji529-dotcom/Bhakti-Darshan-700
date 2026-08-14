package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import kotlin.random.Random

private data class FlowerParticle(
    val startXRatio: Float,
    val speedRatio: Float,
    val size: Float,
    val color: Color,
    val rotationSpeed: Float
)

@Composable
fun FlowerShowerEffect(
    isActive: Boolean,
    modifier: Modifier = Modifier
) {
    if (!isActive) return

    val progress = remember { Animatable(0f) }

    val particles = remember {
        val colors = listOf(
            Color(0xFFFF9800), // Marigold orange
            Color(0xFFFFEB3B), // Yellow marigold
            Color(0xFFE91E63), // Rose petal pink
            Color(0xFFFF5722), // Deep saffron
            Color(0xFFFFFFFF)  // White jasmine
        )
        List(32) {
            FlowerParticle(
                startXRatio = Random.nextFloat(),
                speedRatio = 0.7f + Random.nextFloat() * 0.6f,
                size = 14f + Random.nextFloat() * 18f,
                color = colors[Random.nextInt(colors.size)],
                rotationSpeed = (Random.nextFloat() - 0.5f) * 720f
            )
        }
    }

    LaunchedEffect(isActive) {
        progress.snapTo(0f)
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 2400, easing = LinearEasing)
        )
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val width = size.width
        val height = size.height

        particles.forEach { p ->
            val curY = (progress.value * height * p.speedRatio) - (1f - p.speedRatio) * 100f
            val curX = (p.startXRatio * width) + kotlin.math.sin((progress.value * 6f + p.startXRatio * 10f).toDouble()).toFloat() * 30f
            val currentRotation = progress.value * p.rotationSpeed

            if (curY in -50f..height + 50f) {
                rotate(degrees = currentRotation, pivot = Offset(curX, curY)) {
                    // Draw a 5-petal flower shape
                    for (angle in 0 until 360 step 72) {
                        rotate(degrees = angle.toFloat(), pivot = Offset(curX, curY)) {
                            drawOval(
                                color = p.color.copy(alpha = 0.85f),
                                topLeft = Offset(curX - p.size * 0.3f, curY - p.size),
                                size = androidx.compose.ui.geometry.Size(p.size * 0.6f, p.size)
                            )
                        }
                    }
                    drawCircle(
                        color = Color(0xFFFFD54F),
                        radius = p.size * 0.25f,
                        center = Offset(curX, curY)
                    )
                }
            }
        }
    }
}
