package com.example.heritageguardai.ui.screens.twin

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.Compare
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.TrendingUp
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.heritageguardai.model.DamageFeature
import com.example.heritageguardai.model.DataPoint
import com.example.heritageguardai.model.ForecastScenario
import com.example.heritageguardai.model.InspectionEntry
import com.example.heritageguardai.model.Monument
import com.example.heritageguardai.model.PipelineStep
import com.example.heritageguardai.ui.components.ConditionPill
import com.example.heritageguardai.ui.components.EyebrowLabel
import com.example.heritageguardai.ui.components.HeritageCard
import com.example.heritageguardai.ui.components.HeritageLineChart
import com.example.heritageguardai.ui.components.HeritageTopBar
import com.example.heritageguardai.ui.components.HgPrimaryButton
import com.example.heritageguardai.ui.components.HgSecondaryButton
import com.example.heritageguardai.ui.components.MenuRowCard
import com.example.heritageguardai.ui.components.PipelineStatusChip
import com.example.heritageguardai.ui.components.QuickActionTile
import com.example.heritageguardai.ui.components.SampleDataBanner
import com.example.heritageguardai.ui.components.SmallSquareIconButton
import com.example.heritageguardai.ui.theme.HgAlertDot
import com.example.heritageguardai.ui.theme.HgAlertText
import com.example.heritageguardai.ui.theme.HgBorder
import com.example.heritageguardai.ui.theme.HgBronze
import com.example.heritageguardai.ui.theme.HgGold
import com.example.heritageguardai.ui.theme.HgGoldSoft
import com.example.heritageguardai.ui.theme.HgInk
import com.example.heritageguardai.ui.theme.HgSandBackdrop
import com.example.heritageguardai.ui.theme.HgSlate
import com.example.heritageguardai.ui.theme.HgWarningDot
import kotlin.math.roundToInt

@Composable
fun ModelGenerationScreen(
    monument: Monument,
    steps: List<PipelineStep>,
    onBack: () -> Unit,
    onOpenViewer: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Generate 3D model", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("DIGITAL TWIN")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Generate 3D model", style = MaterialTheme.typography.displaySmall)
                Text(
                    "Photogrammetry pipeline preview for ${monument.name}.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(HgSandBackdrop)
                    .border(1.dp, HgBorder, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = monument.isolatedImageRes),
                    contentDescription = "3D mesh preview",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp)
                )
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(10.dp),
                    shape = RoundedCornerShape(8.dp),
                    color = HgGoldSoft
                ) {
                    Text(
                        "Preview process",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, letterSpacing = 0.2.sp),
                        color = HgBronze,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
            HeritageCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Processing", style = MaterialTheme.typography.titleSmall)
                    Text("72%", style = MaterialTheme.typography.titleSmall, color = HgBronze)
                }
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { 0.72f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(999.dp)),
                    color = HgGold,
                    trackColor = HgGoldSoft
                )
            }
            steps.forEach { step ->
                HeritageCard(contentPadding = PaddingValues(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(step.title, style = MaterialTheme.typography.titleSmall)
                            Text(step.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        PipelineStatusChip(step.status)
                    }
                }
            }
            HgPrimaryButton(text = "Open 3D model", icon = Icons.Rounded.ViewInAr, onClick = onOpenViewer)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun Interactive3DViewerScreen(
    monument: Monument,
    title: String,
    eyebrow: String,
    useArchitectureImage: Boolean,
    onBack: () -> Unit,
    onOpenOtherViewer: () -> Unit,
    otherViewerLabel: String,
    onOpenDamageMap: () -> Unit,
    onOpenFuture3D: () -> Unit,
    onOpenGenerate: () -> Unit
) {
    var rotationY by remember { mutableFloatStateOf(0f) }
    var zoom by remember { mutableFloatStateOf(1f) }
    var selectedAngle by remember { mutableStateOf("Front") }
    var showOverlay by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = title, onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel(eyebrow)
                Spacer(modifier = Modifier.height(4.dp))
                Text(title, style = MaterialTheme.typography.displaySmall)
                Text(
                    "${monument.name} · Drag to rotate, tap presets or zoom",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(290.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(HgSandBackdrop)
                    .border(1.dp, HgBorder, RoundedCornerShape(18.dp))
                    .pointerInput(Unit) {
                        detectDragGestures { change, dragAmount ->
                            change.consume()
                            rotationY = (rotationY + dragAmount.x * 0.45f).coerceIn(-65f, 65f)
                        }
                    }
            ) {
                // Subtle architectural orbit grid floor
                Canvas(modifier = Modifier.fillMaxSize()) {
                    drawCircle(
                        color = HgGold.copy(alpha = 0.2f),
                        radius = size.minDimension * 0.42f,
                        center = Offset(size.width / 2f, size.height * 0.85f)
                    )
                }
                Image(
                    painter = painterResource(
                        id = if (useArchitectureImage) monument.heroImageRes else monument.isolatedImageRes
                    ),
                    contentDescription = title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            scaleX = zoom
                            scaleY = zoom
                            this.rotationY = rotationY
                            cameraDistance = 12f * density
                        }
                )
                if (showOverlay) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        drawCircle(
                            color = HgAlertDot.copy(alpha = 0.35f),
                            radius = 18.dp.toPx(),
                            center = Offset(size.width * 0.50f, size.height * 0.38f)
                        )
                        drawCircle(
                            color = HgWarningDot.copy(alpha = 0.35f),
                            radius = 22.dp.toPx(),
                            center = Offset(size.width * 0.52f, size.height * 0.72f)
                        )
                    }
                }
                // Right zoom stack
                Column(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    SmallSquareIconButton(Icons.Rounded.Add, "Zoom in", size = 34.dp, onClick = { zoom = (zoom + 0.15f).coerceAtMost(1.8f) })
                    SmallSquareIconButton(Icons.Rounded.Remove, "Zoom out", size = 34.dp, onClick = { zoom = (zoom - 0.15f).coerceAtLeast(0.8f) })
                    SmallSquareIconButton(Icons.Rounded.Refresh, "Reset view", size = 34.dp, onClick = {
                        rotationY = 0f
                        zoom = 1f
                        selectedAngle = "Front"
                    })
                }
                // Angle presets pill row
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(10.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.92f))
                        .border(1.dp, HgBorder, RoundedCornerShape(10.dp))
                        .padding(3.dp),
                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    listOf("Left" to -35f, "Front" to 0f, "Right" to 35f).forEach { (label, angle) ->
                        val active = selectedAngle == label
                        Surface(
                            modifier = Modifier.clickable {
                                selectedAngle = label
                                rotationY = angle
                            },
                            shape = RoundedCornerShape(7.dp),
                            color = if (active) HgGold else Color.Transparent
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, letterSpacing = 0.2.sp),
                                color = if (active) HgInk else HgSlate,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                HgSecondaryButton(
                    text = if (showOverlay) "Damage overlay on" else "Damage overlay off",
                    icon = Icons.Rounded.Layers,
                    onClick = { showOverlay = !showOverlay },
                    modifier = Modifier.weight(1f)
                )
                SmallSquareIconButton(
                    icon = Icons.Rounded.Fullscreen,
                    contentDescription = "Damage map",
                    size = 48.dp,
                    onClick = onOpenDamageMap
                )
            }
            HeritageCard(containerColor = HgGoldSoft.copy(alpha = 0.5f), borderColor = HgGold.copy(alpha = 0.3f)) {
                Text("Interactive model preview", style = MaterialTheme.typography.titleSmall)
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    "Drag horizontally to orbit, pick a viewpoint preset, or zoom in. This placeholder represents an image-based 3D digital twin preview.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            HgPrimaryButton(text = "View future visualisation", onClick = onOpenFuture3D)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                HgSecondaryButton(text = otherViewerLabel, onClick = onOpenOtherViewer, modifier = Modifier.weight(1f))
                HgSecondaryButton(text = "Generate model", onClick = onOpenGenerate, modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun DamageLocationVisualizationScreen(
    monument: Monument,
    features: List<DamageFeature>,
    onBack: () -> Unit,
    onOpenCrackResults: () -> Unit,
    onOpenErosionResults: () -> Unit
) {
    var selected by remember { mutableStateOf(features.first()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Damage locations", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("SPATIAL MAPPING")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Damage location map", style = MaterialTheme.typography.displaySmall)
                Text(
                    "Tap numbered pins to inspect mapped surface anomalies.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(290.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(HgSandBackdrop)
                    .border(1.dp, HgBorder, RoundedCornerShape(18.dp))
            ) {
                Image(
                    painter = painterResource(id = monument.isolatedImageRes),
                    contentDescription = "Damage map",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(14.dp)
                )
                features.forEachIndexed { idx, feature ->
                    val isSelected = selected.id == feature.id
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .offset {
                                    IntOffset(
                                        x = ((feature.markerX - 0.08f) * 260.dp.toPx()).roundToInt(),
                                        y = ((feature.markerY - 0.08f) * 240.dp.toPx()).roundToInt()
                                    )
                                }
                                .size(if (isSelected) 34.dp else 28.dp)
                                .clip(CircleShape)
                                .background(if (isSelected) HgAlertDot else HgGold)
                                .border(2.dp, Color.White, CircleShape)
                                .clickable { selected = feature },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${idx + 1}",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = 0.sp),
                                color = Color.White
                            )
                        }
                    }
                }
            }
            HeritageCard(borderColor = HgGold) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        EyebrowLabel("Selected zone · ${selected.region}")
                        Text(selected.name, style = MaterialTheme.typography.titleMedium)
                    }
                    ConditionPill(selected.severity)
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(selected.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(modifier = Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Metric: ${selected.metricValue}", style = MaterialTheme.typography.titleSmall, color = HgAlertText)
                    Text("Sample confidence: ${selected.confidencePercent}%", style = MaterialTheme.typography.bodySmall, color = HgSlate)
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                HgPrimaryButton(text = "Crack report", onClick = onOpenCrackResults, modifier = Modifier.weight(1f))
                HgSecondaryButton(text = "Erosion report", onClick = onOpenErosionResults, modifier = Modifier.weight(1f))
            }
            SampleDataBanner()
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun DigitalTwinDashboardScreen(
    monument: Monument,
    onBack: () -> Unit,
    onOpen3DViewer: () -> Unit,
    onOpen3DMonument: () -> Unit,
    onOpenTimeline: () -> Unit,
    onOpenComparison: () -> Unit,
    onOpenForecast: () -> Unit,
    onOpenEnvironment: () -> Unit,
    onOpenRestoration: () -> Unit,
    onOpenReports: () -> Unit,
    onOpenDamageMap: () -> Unit,
    onUpdateInspection: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "HeritageGuard AI", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("DIGITAL TWIN")
                Spacer(modifier = Modifier.height(4.dp))
                Text(monument.name, style = MaterialTheme.typography.displaySmall)
                Text(
                    "A living record of condition and change.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(HgSandBackdrop)
                    .border(1.dp, HgBorder, RoundedCornerShape(16.dp))
                    .clickable(onClick = onOpen3DViewer)
            ) {
                Image(
                    painter = painterResource(id = monument.isolatedImageRes),
                    contentDescription = monument.name,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp)
                )
                Box(modifier = Modifier.align(Alignment.TopStart).padding(10.dp)) {
                    ConditionPill(monument.condition)
                }
                SmallSquareIconButton(
                    icon = Icons.Rounded.ViewInAr,
                    contentDescription = "Open 3D viewer",
                    containerColor = HgGoldSoft,
                    tint = HgBronze,
                    onClick = onOpen3DViewer,
                    modifier = Modifier.align(Alignment.BottomEnd).padding(10.dp)
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                HeritageCard(modifier = Modifier.weight(1f), contentPadding = PaddingValues(12.dp)) {
                    Text("${monument.crackWidthMm} mm", style = MaterialTheme.typography.titleLarge, color = HgAlertText)
                    Text("Crack width", style = MaterialTheme.typography.bodySmall, color = HgSlate, maxLines = 1)
                }
                HeritageCard(modifier = Modifier.weight(1f), contentPadding = PaddingValues(12.dp)) {
                    Text("${monument.erosionPercent}%", style = MaterialTheme.typography.titleLarge)
                    Text("Erosion", style = MaterialTheme.typography.bodySmall, color = HgSlate, maxLines = 1)
                }
                HeritageCard(modifier = Modifier.weight(1f), contentPadding = PaddingValues(12.dp)) {
                    Text("${monument.humidityPercent}%", style = MaterialTheme.typography.titleLarge)
                    Text("Humidity", style = MaterialTheme.typography.bodySmall, color = HgSlate, maxLines = 1)
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    QuickActionTile("Inspection timeline", Icons.Rounded.History, onOpenTimeline, Modifier.weight(1f))
                    QuickActionTile("Compare damage", Icons.Rounded.Compare, onOpenComparison, Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    QuickActionTile("Future prediction", Icons.Rounded.TrendingUp, onOpenForecast, Modifier.weight(1f))
                    QuickActionTile("Environment", Icons.Rounded.WbSunny, onOpenEnvironment, Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    QuickActionTile("Restoration studio", Icons.Rounded.AutoFixHigh, onOpenRestoration, Modifier.weight(1f))
                    QuickActionTile("Inspection reports", Icons.Rounded.Description, onOpenReports, Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    QuickActionTile("3D Monument", Icons.Rounded.AccountBalance, onOpen3DMonument, Modifier.weight(1f))
                    QuickActionTile("Damage locations", Icons.Rounded.LocationOn, onOpenDamageMap, Modifier.weight(1f))
                }
            }
            HgPrimaryButton(text = "Update inspection", onClick = onUpdateInspection)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun InspectionTimelineScreen(
    monument: Monument,
    series: List<DataPoint>,
    inspections: List<InspectionEntry>,
    onBack: () -> Unit,
    onCompare: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Inspection timeline", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("HISTORICAL RECORD")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Inspection timeline", style = MaterialTheme.typography.displaySmall)
                Text(
                    "${monument.name} · Observed crack progression",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            HeritageCard {
                Text("Maximum crack width (mm)", style = MaterialTheme.typography.titleSmall)
                Text("Sample progression across recorded visits", style = MaterialTheme.typography.bodySmall, color = HgSlate)
                Spacer(modifier = Modifier.height(12.dp))
                HeritageLineChart(points = series, lineColor = HgGold, unit = "mm")
            }
            Text("Site observations", style = MaterialTheme.typography.titleMedium)
            inspections.forEach { entry ->
                MenuRowCard(
                    title = entry.title,
                    subtitle = "${entry.date} · ${entry.crackWidthMm} mm crack · ${entry.observer}",
                    icon = Icons.Rounded.History,
                    trailing = { ConditionPill(entry.status) },
                    onClick = onCompare
                )
            }
            HgPrimaryButton(text = "Compare inspections", icon = Icons.Rounded.Compare, onClick = onCompare)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun HistoricalComparisonScreen(
    monument: Monument,
    series: List<DataPoint>,
    onBack: () -> Unit,
    onOpenForecast: () -> Unit
) {
    var split by remember { mutableFloatStateOf(0.5f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Historical comparison", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("CHANGE DETECTION")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Historical comparison", style = MaterialTheme.typography.displaySmall)
                Text(
                    "${monument.name} · Slide to compare baseline vs latest",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .clip(RoundedCornerShape(16.dp))
            ) {
                // BEFORE (left / full base)
                Image(
                    painter = painterResource(id = monument.heroImageRes),
                    contentDescription = "Before baseline",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                // AFTER tinted overlay clipped by slider
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(1f - split)
                        .align(Alignment.CenterEnd)
                        .clipToBounds()
                        .background(
                            Brush.horizontalGradient(
                                listOf(HgAlertDot.copy(alpha = 0.28f), HgGold.copy(alpha = 0.16f))
                            )
                        )
                )
                // Divider line
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(2.5.dp)
                        .align(Alignment.CenterStart)
                        .offset { IntOffset((split * 320.dp.toPx()).roundToInt(), 0) }
                        .background(Color.White)
                )
                Surface(
                    modifier = Modifier.align(Alignment.TopStart).padding(10.dp),
                    shape = RoundedCornerShape(6.dp),
                    color = HgInk.copy(alpha = 0.72f)
                ) {
                    Text("BEFORE", style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp), color = Color.White, modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp))
                }
                Surface(
                    modifier = Modifier.align(Alignment.TopEnd).padding(10.dp),
                    shape = RoundedCornerShape(6.dp),
                    color = HgAlertDot
                ) {
                    Text("AFTER", style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp), color = Color.White, modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp))
                }
            }
            Column {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Before / After", style = MaterialTheme.typography.titleSmall)
                    Text("${(split * 100).toInt()}%", style = MaterialTheme.typography.labelMedium, color = HgBronze)
                }
                Slider(
                    value = split,
                    onValueChange = { split = it },
                    colors = SliderDefaults.colors(
                        thumbColor = HgGold,
                        activeTrackColor = HgGold,
                        inactiveTrackColor = HgGoldSoft
                    )
                )
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("1 Feb 2025 · 1.4 mm", style = MaterialTheme.typography.bodySmall, color = HgSlate)
                    Text("1 Mar 2026 · 2.4 mm", style = MaterialTheme.typography.bodySmall, color = HgAlertText)
                }
            }
            HeritageCard {
                Text("Observed crack progression", style = MaterialTheme.typography.titleSmall)
                Spacer(modifier = Modifier.height(10.dp))
                HeritageLineChart(points = series, lineColor = HgGold, unit = "mm", height = 140.dp)
            }
            HgPrimaryButton(text = "Open future forecast", onClick = onOpenForecast)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun Future3DVisualisationScreen(
    monument: Monument,
    scenarios: List<ForecastScenario>,
    onBack: () -> Unit,
    onOpenRestoration: () -> Unit
) {
    var selectedIdx by remember { mutableIntStateOf(3) }
    val selected = scenarios[selectedIdx]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Future 3D visualisation", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("PROJECTED DIGITAL TWIN")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Future 3D visualisation", style = MaterialTheme.typography.displaySmall)
                Text(
                    "Compare current baseline against ${selected.year} sample scenario.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                scenarios.forEachIndexed { idx, s ->
                    val active = idx == selectedIdx
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clickable { selectedIdx = idx },
                        shape = RoundedCornerShape(10.dp),
                        color = if (active) HgGold else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, if (active) HgGold else MaterialTheme.colorScheme.outline)
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(vertical = 10.dp)) {
                            Text("${s.year}", style = MaterialTheme.typography.labelLarge, color = if (active) HgInk else MaterialTheme.colorScheme.onSurface)
                        }
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(210.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(HgSandBackdrop)
                            .border(1.dp, HgBorder, RoundedCornerShape(14.dp))
                    ) {
                        Image(
                            painter = painterResource(id = monument.isolatedImageRes),
                            contentDescription = "Current state",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.fillMaxSize().padding(8.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Current (2026)", style = MaterialTheme.typography.labelMedium, color = HgSlate)
                }
                Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(210.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(HgSandBackdrop)
                            .border(1.dp, HgAlertDot.copy(alpha = 0.5f), RoundedCornerShape(14.dp))
                    ) {
                        Image(
                            painter = painterResource(id = monument.isolatedImageRes),
                            contentDescription = "Projected state",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.fillMaxSize().padding(8.dp)
                        )
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val alpha = (selected.riskScore / 100f) * 0.48f
                            drawCircle(
                                color = HgAlertDot.copy(alpha = alpha),
                                radius = 34.dp.toPx(),
                                center = Offset(size.width * 0.5f, size.height * 0.36f)
                            )
                            drawCircle(
                                color = HgWarningDot.copy(alpha = alpha),
                                radius = 36.dp.toPx(),
                                center = Offset(size.width * 0.5f, size.height * 0.76f)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Projected (${selected.year})", style = MaterialTheme.typography.labelMedium, color = HgAlertText)
                }
            }
            HeritageCard {
                Text("Projected surface delta", style = MaterialTheme.typography.titleSmall)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "Estimated crack width: ${selected.projectedCrackMm} mm · Surface erosion: ${selected.projectedErosionPercent}% · Risk score: ${selected.riskScore}/100",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
            }
            HgPrimaryButton(text = "Explore restoration studio", icon = Icons.Rounded.AutoFixHigh, onClick = onOpenRestoration)
            SampleDataBanner()
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}
