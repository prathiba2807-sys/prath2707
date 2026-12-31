package com.example.heritageguardai.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

/**
 * Shimmer loading effect for loading states across screens.
 */
@Composable
fun Modifier.shimmerLoading(): Modifier = composed {
    val transition = rememberInfiniteTransition(label = "shimmer")
    val translateAnim by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1100, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmerTranslate"
    )

    val isDark = MaterialTheme.colorScheme.background.red < 0.2f
    val shimmerColors = if (isDark) {
        listOf(
            Color(0xFF28221B),
            Color(0xFF383025),
            Color(0xFF28221B)
        )
    } else {
        listOf(
            Color(0xFFECE4D3),
            Color(0xFFF8F3EC),
            Color(0xFFECE4D3)
        )
    }

    val brush = Brush.linearGradient(
        colors = shimmerColors,
        start = Offset.Zero,
        end = Offset(x = translateAnim, y = translateAnim)
    )

    background(brush)
}

/**
 * Shimmer box placeholder.
 */
@Composable
fun ShimmerBox(
    modifier: Modifier = Modifier,
    height: Dp = 20.dp,
    shape: RoundedCornerShape = RoundedCornerShape(8.dp)
) {
    Box(
        modifier = modifier
            .height(height)
            .clip(shape)
            .shimmerLoading()
    )
}

/**
 * Animated count-up number text.
 */
@Composable
fun CountUpNumberText(
    targetNumber: Int,
    modifier: Modifier = Modifier,
    style: androidx.compose.ui.text.TextStyle = MaterialTheme.typography.titleLarge,
    color: Color = MaterialTheme.colorScheme.onSurface,
    prefix: String = "",
    suffix: String = ""
) {
    var displayedValue by remember { mutableStateOf(0) }

    LaunchedEffect(targetNumber) {
        val steps = 20
        val increment = targetNumber / steps.toFloat()
        for (i in 1..steps) {
            displayedValue = (increment * i).toInt()
            delay(35)
        }
        displayedValue = targetNumber
    }

    Text(
        text = "$prefix$displayedValue$suffix",
        style = style,
        color = color,
        modifier = modifier
    )
}
