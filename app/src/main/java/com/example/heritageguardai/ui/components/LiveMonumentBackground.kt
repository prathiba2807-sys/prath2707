package com.example.heritageguardai.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.heritageguardai.R
import com.example.heritageguardai.ui.theme.HgAntiqueGold
import com.example.heritageguardai.ui.theme.HgCyan
import com.example.heritageguardai.ui.theme.HgMidnightNavy
import kotlinx.coroutines.delay

data class MonumentSlide(
    val name: String,
    val imageRes: Int,
    val location: String
)

val defaultMonumentSlides = listOf(
    MonumentSlide("Thanjavur Temple Gopuram", R.drawable.img_thanjavur_temple, "Tamil Nadu, India"),
    MonumentSlide("Stone Chariot & Relief", R.drawable.img_monument_elephant, "Hampi, Karnataka"),
    MonumentSlide("Temple Guardian Sculpture", R.drawable.img_sculpture_isolated, "Hoysala Architecture"),
    MonumentSlide("Historical Relief Wall", R.drawable.img_sculpture_relief, "Ancient Heritage Site")
)

/**
 * Live Monument Background providing animated parallax, zoom, gold particles, cyan scan sweep,
 * and 8-second crossfade between monuments.
 */
@Composable
fun LiveMonumentBackground(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    reduceMotion: Boolean = false,
    content: @Composable BoxScope.() -> Unit
) {
    if (!enabled) {
        Box(modifier = modifier.fillMaxSize()) {
            content()
        }
        return
    }

    var currentIndex by remember { mutableStateOf(0) }
    var touchOffset by remember { mutableStateOf(Offset.Zero) }

    // Change monument every 8 seconds if motion is enabled
    LaunchedEffect(reduceMotion) {
        if (!reduceMotion) {
            while (true) {
                delay(8000)
                currentIndex = (currentIndex + 1) % defaultMonumentSlides.size
            }
        }
    }

    // Infinite zoom & parallax animation
    val infiniteTransition = rememberInfiniteTransition(label = "liveBg")
    val zoomAnim by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (reduceMotion) 1f else 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(8000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "zoom"
    )

    val scanSweepAnim by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(5000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "scanSweep"
    )

    val currentSlide = defaultMonumentSlides[currentIndex]

    Box(
        modifier = modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectDragGestures { change, dragAmount ->
                    change.consume()
                    touchOffset = Offset(
                        (touchOffset.x + dragAmount.x * 0.1f).coerceIn(-30f, 30f),
                        (touchOffset.y + dragAmount.y * 0.1f).coerceIn(-30f, 30f)
                    )
                }
            }
    ) {
        // Animated background crossfade between monument images
        AnimatedContent(
            targetState = currentSlide,
            transitionSpec = {
                fadeIn(animationSpec = tween(1200)) togetherWith fadeOut(animationSpec = tween(1200))
            },
            label = "monumentCrossfade"
        ) { slide ->
            Box(modifier = Modifier.fillMaxSize()) {
                Image(
                    painter = painterResource(id = slide.imageRes),
                    contentDescription = slide.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer(
                            scaleX = zoomAnim,
                            scaleY = zoomAnim,
                            translationX = touchOffset.x,
                            translationY = touchOffset.y
                        )
                )
            }
        }

        // Dark gradient overlay for text readability (#0B1426 at 82% opacity)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            HgMidnightNavy.copy(alpha = 0.65f),
                            HgMidnightNavy.copy(alpha = 0.84f),
                            HgMidnightNavy.copy(alpha = 0.92f)
                        )
                    )
                )
        )

        // Drifting Gold Particles & Cyan Scan Sweep
        if (!reduceMotion) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val random = kotlin.random.Random(123)
                repeat(25) { i ->
                    val x = (random.nextFloat() * size.width + (scanSweepAnim * (i % 3 + 1) * 0.15f)) % size.width
                    val y = (random.nextFloat() * size.height - (scanSweepAnim * (i % 2 + 1) * 0.3f) + size.height) % size.height
                    drawCircle(
                        color = HgAntiqueGold.copy(alpha = 0.5f + (i % 3) * 0.15f),
                        radius = (1.5f + (i % 3)) * 1.2.dp.toPx(),
                        center = Offset(x, y)
                    )
                }
            }
        }

        // Current monument name badge at bottom
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 20.dp, bottom = 85.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = HgMidnightNavy.copy(alpha = 0.75f),
                border = BorderStroke(1.dp, HgCyan.copy(alpha = 0.4f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(HgCyan)
                    )
                    Text(
                        text = "${currentSlide.name} · ${currentSlide.location}",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp, fontWeight = FontWeight.SemiBold),
                        color = Color.White
                    )
                }
            }
        }

        // Foreground app content
        content()
    }
}
