package com.example.heritageguardai.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.heritageguardai.model.DataPoint
import com.example.heritageguardai.ui.theme.HgCardWhite
import com.example.heritageguardai.ui.theme.HgDivider
import com.example.heritageguardai.ui.theme.HgGold
import com.example.heritageguardai.ui.theme.HgGoldSoft
import com.example.heritageguardai.ui.theme.HgSlate
import kotlin.math.max

@Composable
fun HeritageLineChart(
    points: List<DataPoint>,
    modifier: Modifier = Modifier,
    lineColor: Color = HgGold,
    unit: String = "",
    height: Dp = 170.dp,
    highlightLast: Boolean = true
) {
    if (points.isEmpty()) return
    val minVal = points.minOf { it.value } * 0.8f
    val maxVal = max(points.maxOf { it.value } * 1.15f, minVal + 1f)

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier
                    .height(height)
                    .padding(end = 6.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "${"%.1f".format(maxVal)}$unit",
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, letterSpacing = 0.sp),
                    color = HgSlate
                )
                Text(
                    text = "${"%.1f".format((maxVal + minVal) / 2f)}$unit",
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, letterSpacing = 0.sp),
                    color = HgSlate
                )
                Text(
                    text = "${"%.1f".format(minVal)}$unit",
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, letterSpacing = 0.sp),
                    color = HgSlate
                )
            }
            Canvas(
                modifier = Modifier
                    .weight(1f)
                    .height(height)
            ) {
                val padY = 12.dp.toPx()
                val usableH = size.height - padY * 2
                val stepX = if (points.size > 1) size.width / (points.size - 1) else 0f

                // Grid lines
                listOf(0f, 0.5f, 1f).forEach { frac ->
                    val y = padY + usableH * frac
                    drawLine(
                        color = HgDivider,
                        start = Offset(0f, y),
                        end = Offset(size.width, y),
                        strokeWidth = 1.dp.toPx()
                    )
                }

                val coords = points.mapIndexed { idx, pt ->
                    val x = idx * stepX
                    val norm = ((pt.value - minVal) / (maxVal - minVal)).coerceIn(0f, 1f)
                    val y = padY + usableH * (1f - norm)
                    Offset(x, y)
                }

                // Fill gradient
                val fillPath = Path().apply {
                    moveTo(coords.first().x, size.height - padY)
                    coords.forEach { lineTo(it.x, it.y) }
                    lineTo(coords.last().x, size.height - padY)
                    close()
                }
                drawPath(
                    path = fillPath,
                    brush = Brush.verticalGradient(
                        colors = listOf(lineColor.copy(alpha = 0.28f), lineColor.copy(alpha = 0.02f)),
                        startY = padY,
                        endY = size.height - padY
                    )
                )

                // Line path
                val linePath = Path().apply {
                    moveTo(coords.first().x, coords.first().y)
                    for (i in 1 until coords.size) {
                        lineTo(coords[i].x, coords[i].y)
                    }
                }
                drawPath(
                    path = linePath,
                    color = lineColor,
                    style = Stroke(width = 2.6.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
                )

                // Data nodes
                coords.forEachIndexed { idx, pt ->
                    val isLast = highlightLast && idx == coords.lastIndex
                    drawCircle(
                        color = HgCardWhite,
                        radius = if (isLast) 6.dp.toPx() else 4.dp.toPx(),
                        center = pt
                    )
                    drawCircle(
                        color = lineColor,
                        radius = if (isLast) 4.dp.toPx() else 2.5.dp.toPx(),
                        center = pt
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 38.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            points.forEach {
                Text(
                    text = it.label,
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, letterSpacing = 0.sp),
                    color = HgSlate
                )
            }
        }
    }
}

@Composable
fun HeritageBarChart(
    points: List<DataPoint>,
    modifier: Modifier = Modifier,
    barColor: Color = HgGold,
    trackColor: Color = HgGoldSoft,
    height: Dp = 150.dp,
    unit: String = ""
) {
    if (points.isEmpty()) return
    val maxVal = max(points.maxOf { it.value } * 1.1f, 1f)

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(height),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.Bottom
        ) {
            points.forEach { pt ->
                val frac = (pt.value / maxVal).coerceIn(0.06f, 1f)
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "${pt.value.toInt()}$unit",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, letterSpacing = 0.sp),
                        color = HgSlate
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Canvas(
                        modifier = Modifier
                            .height(height - 36.dp)
                            .fillMaxWidth(0.54f)
                    ) {
                        val radius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
                        drawRoundRect(
                            color = trackColor,
                            cornerRadius = radius,
                            size = size
                        )
                        val barH = size.height * frac
                        drawRoundRect(
                            color = barColor,
                            topLeft = Offset(0f, size.height - barH),
                            size = Size(size.width, barH),
                            cornerRadius = radius
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = pt.label,
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, letterSpacing = 0.sp),
                        color = HgSlate,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
fun ScoreRingGauge(
    score: Int,
    label: String,
    ringColor: Color = HgGold,
    trackColor: Color = HgGoldSoft,
    size: Dp = 92.dp
) {
    Box(contentAlignment = Alignment.Center, modifier = Modifier.size(size)) {
        Canvas(modifier = Modifier.size(size)) {
            val stroke = 9.dp.toPx()
            drawArc(
                color = trackColor,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(width = stroke, cap = StrokeCap.Round)
            )
            drawArc(
                color = ringColor,
                startAngle = -90f,
                sweepAngle = (score.coerceIn(0, 100) / 100f) * 360f,
                useCenter = false,
                style = Stroke(width = stroke, cap = StrokeCap.Round)
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "$score",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, letterSpacing = 0.4.sp),
                color = HgSlate
            )
        }
    }
}

@Composable
fun ChartLegendDot(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(color)
        )
        Spacer(modifier = Modifier.size(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = HgSlate
        )
    }
}
