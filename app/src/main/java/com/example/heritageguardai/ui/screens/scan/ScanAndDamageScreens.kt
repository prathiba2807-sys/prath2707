package com.example.heritageguardai.ui.screens.scan

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddPhotoAlternate
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.CenterFocusStrong
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Collections
import androidx.compose.material.icons.rounded.Grain
import androidx.compose.material.icons.rounded.HelpOutline
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.Rotate90DegreesCcw
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.heritageguardai.model.DamageFeature
import com.example.heritageguardai.model.DataPoint
import com.example.heritageguardai.model.Monument
import com.example.heritageguardai.model.PipelineStep
import com.example.heritageguardai.model.PipelineStepStatus
import com.example.heritageguardai.ui.components.ChartLegendDot
import com.example.heritageguardai.ui.components.ConditionPill
import com.example.heritageguardai.ui.components.DashedUploadCard
import com.example.heritageguardai.ui.components.EyebrowLabel
import com.example.heritageguardai.ui.components.HeritageBarChart
import com.example.heritageguardai.ui.components.HeritageCard
import com.example.heritageguardai.ui.components.HeritageTopBar
import com.example.heritageguardai.ui.components.HgPrimaryButton
import com.example.heritageguardai.ui.components.HgSecondaryButton
import com.example.heritageguardai.ui.components.IconBadgeBox
import com.example.heritageguardai.ui.components.MenuRowCard
import com.example.heritageguardai.ui.components.PipelineStatusChip
import com.example.heritageguardai.ui.components.SampleDataBanner
import com.example.heritageguardai.ui.components.SmallSquareIconButton
import com.example.heritageguardai.ui.theme.HgAlertBg
import com.example.heritageguardai.ui.theme.HgAlertDot
import com.example.heritageguardai.ui.theme.HgAlertText
import com.example.heritageguardai.ui.theme.HgBorder
import com.example.heritageguardai.ui.theme.HgBronze
import com.example.heritageguardai.ui.theme.HgGold
import com.example.heritageguardai.ui.theme.HgGoldSoft
import com.example.heritageguardai.ui.theme.HgInk
import com.example.heritageguardai.ui.theme.HgSlate
import com.example.heritageguardai.ui.theme.HgStableBg
import com.example.heritageguardai.ui.theme.HgStableDot
import com.example.heritageguardai.ui.theme.HgStableText
import com.example.heritageguardai.ui.theme.HgWarningBg
import com.example.heritageguardai.ui.theme.HgWarningDot
import kotlinx.coroutines.delay

@Composable
fun CameraScanScreen(
    monument: Monument,
    onBack: () -> Unit,
    onOpenGuide: () -> Unit,
    onOpenUpload: () -> Unit,
    onOpenReview: () -> Unit,
    onStartAnalysis: () -> Unit
) {
    var captureCount by remember { mutableStateOf(3) }
    val infinite = rememberInfiniteTransition(label = "scanLine")
    val scanProgress by infinite.animateFloat(
        initialValue = 0.14f,
        targetValue = 0.86f,
        animationSpec = infiniteRepeatable(
            animation = tween(2600, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scanProgress"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(
            title = "AI Heritage Vision",
            onBack = onBack,
            trailingIcon = Icons.Rounded.Close,
            onTrailingClick = onBack
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(355.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(HgInk)
            ) {
                Image(
                    painter = painterResource(id = monument.heroImageRes),
                    contentDescription = "Camera viewfinder preview",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val bracketLen = 30.dp.toPx()
                    val stroke = 3.dp.toPx()
                    val pad = 22.dp.toPx()
                    val w = size.width
                    val h = size.height
                    // Corner reticles
                    drawLine(HgGold, Offset(pad, pad), Offset(pad + bracketLen, pad), stroke, StrokeCap.Round)
                    drawLine(HgGold, Offset(pad, pad), Offset(pad, pad + bracketLen), stroke, StrokeCap.Round)
                    drawLine(HgGold, Offset(w - pad, pad), Offset(w - pad - bracketLen, pad), stroke, StrokeCap.Round)
                    drawLine(HgGold, Offset(w - pad, pad), Offset(w - pad, pad + bracketLen), stroke, StrokeCap.Round)
                    drawLine(HgGold, Offset(pad, h - pad), Offset(pad + bracketLen, h - pad), stroke, StrokeCap.Round)
                    drawLine(HgGold, Offset(pad, h - pad), Offset(pad, h - pad - bracketLen), stroke, StrokeCap.Round)
                    drawLine(HgGold, Offset(w - pad, h - pad), Offset(w - pad - bracketLen, h - pad), stroke, StrokeCap.Round)
                    drawLine(HgGold, Offset(w - pad, h - pad), Offset(w - pad, h - pad - bracketLen), stroke, StrokeCap.Round)
                    // Moving golden scan line
                    val y = h * scanProgress
                    drawLine(
                        brush = Brush.horizontalGradient(
                            colors = listOf(Color.Transparent, HgGold, Color.Transparent)
                        ),
                        start = Offset(pad, y),
                        end = Offset(w - pad, y),
                        strokeWidth = 2.5.dp.toPx()
                    )
                }
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp),
                    shape = RoundedCornerShape(8.dp),
                    color = HgInk.copy(alpha = 0.7f)
                ) {
                    Text(
                        text = "● SAMPLE VIEWFINDER",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, letterSpacing = 0.8.sp),
                        color = HgGold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                SmallSquareIconButton(
                    icon = Icons.Rounded.HelpOutline,
                    contentDescription = "Capture guide",
                    containerColor = HgInk.copy(alpha = 0.65f),
                    borderColor = HgGold.copy(alpha = 0.4f),
                    tint = Color.White,
                    onClick = onOpenGuide,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                )
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 14.dp),
                    shape = RoundedCornerShape(999.dp),
                    color = HgInk.copy(alpha = 0.78f)
                ) {
                    Text(
                        text = "Center the sculpture in frame",
                        style = MaterialTheme.typography.labelMedium,
                        color = HgGold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }

            // Capture bar (Upload / Shutter / Review Captures)
            HeritageCard(contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .clickable(onClick = onOpenUpload)
                            .padding(8.dp)
                    ) {
                        Icon(Icons.Rounded.AddPhotoAlternate, contentDescription = "Upload", tint = HgInk, modifier = Modifier.size(22.dp))
                        Text("Upload", style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.sp), color = HgSlate)
                    }
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(HgGold)
                            .border(3.dp, HgGoldSoft, CircleShape)
                            .clickable { captureCount++ },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Rounded.PhotoCamera, contentDescription = "Capture frame", tint = HgInk, modifier = Modifier.size(26.dp))
                    }
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .clickable(onClick = onOpenReview)
                            .padding(8.dp)
                    ) {
                        Icon(Icons.Rounded.Collections, contentDescription = "Captures", tint = HgInk, modifier = Modifier.size(22.dp))
                        Text("$captureCount captures", style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.sp), color = HgSlate)
                    }
                }
            }

            HgPrimaryButton(
                text = "Start AI analysis",
                icon = Icons.Rounded.AutoAwesome,
                onClick = onStartAnalysis
            )
            Text(
                text = "Capture front, side and detail views for better coverage. Camera preview uses a sample sculpture photograph.",
                style = MaterialTheme.typography.bodySmall,
                color = HgSlate,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun CaptureGuideScreen(
    monument: Monument,
    onBack: () -> Unit,
    onOpenScanner: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Capture guide", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("HERITAGE VISION")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Capture guide", style = MaterialTheme.typography.displaySmall)
                Text(
                    "Photograph the same sculpture from multiple positions.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Image(
                painter = painterResource(id = monument.heroImageRes),
                contentDescription = "Sample guide framing",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(175.dp)
                    .clip(RoundedCornerShape(16.dp))
            )
            GuideTile("Front view", "Frame the entire sculpture, including the base.", Icons.Rounded.CenterFocusStrong)
            GuideTile("Oblique views", "Move 35–45° to each side and keep an even distance.", Icons.Rounded.Rotate90DegreesCcw)
            GuideTile("Surface detail", "Capture visible cracks with a steady hand and clear visibility.", Icons.Rounded.Grain)
            GuideTile("Even lighting", "Avoid glare, harsh shadows and motion blur.", Icons.Rounded.LightMode)
            Spacer(modifier = Modifier.height(4.dp))
            HgPrimaryButton(text = "Open scanner", icon = Icons.Rounded.CameraAlt, onClick = onOpenScanner)
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun GuideTile(title: String, desc: String, icon: ImageVector) {
    HeritageCard(contentPadding = PaddingValues(12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconBadgeBox(icon = icon, size = 38.dp)
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall)
                Text(desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun ImageUploadScreen(
    monument: Monument,
    onBack: () -> Unit,
    onStartAnalysis: () -> Unit
) {
    var selectedUri by remember { mutableStateOf<Uri?>(null) }
    val picker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri -> selectedUri = uri }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Upload sculpture photo", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("HERITAGE VISION")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Upload photographs", style = MaterialTheme.typography.displaySmall)
                Text(
                    "Select high-resolution monument images from your device to preview the inspection flow.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            DashedUploadCard(
                title = if (selectedUri != null) "Image selected from gallery ✓" else "Tap to choose image",
                subtitle = if (selectedUri != null) selectedUri.toString().takeLast(38) else "Supports JPEG, PNG · Max preview batch: 12 images",
                icon = Icons.Rounded.AddPhotoAlternate,
                height = 140.dp,
                onClick = {
                    picker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                }
            )
            Text("Preview thumbnail", style = MaterialTheme.typography.titleSmall)
            Image(
                painter = painterResource(id = monument.heroImageRes),
                contentDescription = "Preview image",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, HgBorder, RoundedCornerShape(16.dp))
            )
            SampleDataBanner("Using sample sculpture imagery for offline UI preview until backend upload APIs are connected.")
            HgPrimaryButton(text = "Continue to AI analysis", icon = Icons.Rounded.AutoAwesome, onClick = onStartAnalysis)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun ReviewCapturesScreen(
    monument: Monument,
    onBack: () -> Unit,
    onAddPhotos: () -> Unit,
    onStartAnalysis: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Review captures", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("HERITAGE VISION")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Review captures", style = MaterialTheme.typography.displaySmall)
                Text(
                    "Check your photos for sharpness and surface coverage.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Image(
                painter = painterResource(id = monument.heroImageRes),
                contentDescription = "Primary capture",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(195.dp)
                    .clip(RoundedCornerShape(16.dp))
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("Front", "Oblique L", "Detail").forEach { label ->
                    Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        Image(
                            painter = painterResource(id = monument.heroImageRes),
                            contentDescription = label,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(72.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .border(1.dp, HgGold.copy(alpha = 0.5f), RoundedCornerShape(10.dp))
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(label, style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.2.sp), color = HgSlate)
                    }
                }
            }
            SampleDataBanner("Sample captures shown. Add more angles in production to improve surface coverage.")
            HgSecondaryButton(text = "Add photos", icon = Icons.Rounded.AddPhotoAlternate, onClick = onAddPhotos)
            HgPrimaryButton(text = "Start AI analysis", icon = Icons.Rounded.AutoAwesome, onClick = onStartAnalysis)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun AiProcessingScreen(
    monument: Monument,
    steps: List<PipelineStep>,
    onBack: () -> Unit,
    onViewAnalysis: () -> Unit
) {
    var progress by remember { mutableFloatStateOf(0.68f) }
    LaunchedEffect(Unit) {
        delay(900)
        progress = 0.88f
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "AI processing", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("HERITAGE VISION")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Analysing the surface", style = MaterialTheme.typography.displaySmall)
                Text(
                    "Sample vision pipeline processing preview.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(175.dp)
                    .clip(RoundedCornerShape(16.dp))
            ) {
                Image(
                    painter = painterResource(id = monument.heroImageRes),
                    contentDescription = "Analysing surface",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(10.dp),
                    shape = RoundedCornerShape(8.dp),
                    color = HgGoldSoft
                ) {
                    Text(
                        "Sample analysis",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, letterSpacing = 0.2.sp),
                        color = HgBronze,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                    )
                }
            }
            HeritageCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Processing", style = MaterialTheme.typography.titleSmall)
                    Text("${(progress * 100).toInt()}%", style = MaterialTheme.typography.titleSmall, color = HgBronze)
                }
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(999.dp)),
                    color = HgGold,
                    trackColor = HgGoldSoft
                )
            }
            steps.forEachIndexed { idx, step ->
                val displayStatus = if (idx == 2 && progress > 0.8f) PipelineStepStatus.COMPLETE else step.status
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
                        PipelineStatusChip(displayStatus)
                    }
                }
            }
            HgPrimaryButton(text = "View analysis", icon = Icons.Rounded.AutoAwesome, onClick = onViewAnalysis)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun DamageAnalysisScreen(
    monument: Monument,
    features: List<DamageFeature>,
    onBack: () -> Unit,
    onOpenCrackResults: () -> Unit,
    onOpenErosionResults: () -> Unit,
    onOpenDamageMap: () -> Unit,
    onSaveResults: () -> Unit
) {
    var showOverlay by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Damage analysis", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("SURFACE ASSESSMENT")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Damage analysis", style = MaterialTheme.typography.displaySmall)
                Text(
                    "${monument.name} · ${monument.lastInspection} · Sample preview",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(195.dp)
                    .clip(RoundedCornerShape(16.dp))
            ) {
                Image(
                    painter = painterResource(id = monument.heroImageRes),
                    contentDescription = "Damage analysis preview",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                if (showOverlay) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val crack = Path().apply {
                            moveTo(size.width * 0.48f, size.height * 0.22f)
                            lineTo(size.width * 0.46f, size.height * 0.34f)
                            lineTo(size.width * 0.51f, size.height * 0.44f)
                            lineTo(size.width * 0.48f, size.height * 0.55f)
                        }
                        drawPath(crack, HgAlertDot, style = Stroke(2.5.dp.toPx(), cap = StrokeCap.Round))
                        // Erosion zone
                        drawCircle(
                            color = HgWarningDot.copy(alpha = 0.38f),
                            radius = 30.dp.toPx(),
                            center = Offset(size.width * 0.52f, size.height * 0.78f)
                        )
                        // Discoloration band
                        drawCircle(
                            color = Color(0xFFD6B56A).copy(alpha = 0.32f),
                            radius = 24.dp.toPx(),
                            center = Offset(size.width * 0.74f, size.height * 0.48f)
                        )
                    }
                }
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(10.dp),
                    shape = RoundedCornerShape(8.dp),
                    color = HgInk.copy(alpha = 0.75f)
                ) {
                    Text(
                        if (showOverlay) "Damage overlay on" else "Overlay hidden",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, letterSpacing = 0.2.sp),
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                    )
                }
            }
            HeritageCard(contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Layers, contentDescription = null, tint = HgBronze, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Show AI segmentation overlay", style = MaterialTheme.typography.titleSmall)
                    }
                    Switch(
                        checked = showOverlay,
                        onCheckedChange = { showOverlay = it },
                        colors = SwitchDefaults.colors(checkedTrackColor = HgGold, checkedThumbColor = HgInk)
                    )
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Detected features", style = MaterialTheme.typography.titleMedium)
                Surface(shape = RoundedCornerShape(999.dp), color = HgAlertBg) {
                    Text(
                        "87% avg confidence (sample)",
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, letterSpacing = 0.2.sp),
                        color = HgAlertText,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
            features.forEach { feature ->
                MenuRowCard(
                    title = feature.name,
                    subtitle = "${feature.region} · ${feature.confidencePercent}% sample confidence",
                    icon = Icons.Rounded.WarningAmber,
                    iconBg = if (feature.severity == com.example.heritageguardai.model.ConditionStatus.STABLE) HgStableBg else HgGoldSoft,
                    iconTint = if (feature.severity == com.example.heritageguardai.model.ConditionStatus.STABLE) HgStableText else HgBronze,
                    trailing = {
                        Column(horizontalAlignment = Alignment.End) {
                            Text(feature.metricValue, style = MaterialTheme.typography.titleSmall, color = HgAlertText)
                            Text("Tap to inspect", style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, letterSpacing = 0.sp), color = HgSlate)
                        }
                    },
                    onClick = {
                        when (feature.id) {
                            "f_cracks" -> onOpenCrackResults()
                            "f_erosion" -> onOpenErosionResults()
                            else -> onOpenDamageMap()
                        }
                    }
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                HgSecondaryButton(text = "Crack details", onClick = onOpenCrackResults, modifier = Modifier.weight(1f))
                HgSecondaryButton(text = "Erosion details", onClick = onOpenErosionResults, modifier = Modifier.weight(1f))
            }
            HgPrimaryButton(text = "Save inspection results", icon = Icons.Rounded.Save, onClick = onSaveResults)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun CrackDetectionResultsScreen(
    monument: Monument,
    breakdown: List<DataPoint>,
    onBack: () -> Unit,
    onOpenDamageMap: () -> Unit,
    onOpenForecast: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Crack detection", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("STRUCTURAL FISSURE PREVIEW")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Crack detection results", style = MaterialTheme.typography.displaySmall)
                Text(
                    "${monument.name} · Sample fissure mapping",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
                    .clip(RoundedCornerShape(16.dp))
            ) {
                Image(
                    painter = painterResource(id = monument.heroImageRes),
                    contentDescription = "Crack detection overlay",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val primary = Path().apply {
                        moveTo(size.width * 0.49f, size.height * 0.16f)
                        lineTo(size.width * 0.46f, size.height * 0.30f)
                        lineTo(size.width * 0.52f, size.height * 0.45f)
                        lineTo(size.width * 0.48f, size.height * 0.62f)
                    }
                    val branch = Path().apply {
                        moveTo(size.width * 0.46f, size.height * 0.30f)
                        lineTo(size.width * 0.38f, size.height * 0.39f)
                    }
                    drawPath(primary, HgAlertDot, style = Stroke(3.dp.toPx(), cap = StrokeCap.Round))
                    drawPath(branch, HgGold, style = Stroke(2.dp.toPx(), cap = StrokeCap.Round))
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                HeritageCard(modifier = Modifier.weight(1f)) {
                    EyebrowLabel("Max width")
                    Text("2.4 mm", style = MaterialTheme.typography.headlineMedium, color = HgAlertText)
                    Text("Upper torso", style = MaterialTheme.typography.bodySmall, color = HgSlate)
                }
                HeritageCard(modifier = Modifier.weight(1f)) {
                    EyebrowLabel("Fissure count")
                    Text("5 zones", style = MaterialTheme.typography.headlineMedium)
                    Text("Sample map", style = MaterialTheme.typography.bodySmall, color = HgSlate)
                }
            }
            HeritageCard {
                Text("Width by sculpture zone (mm)", style = MaterialTheme.typography.titleSmall)
                Spacer(modifier = Modifier.height(10.dp))
                HeritageBarChart(points = breakdown, barColor = HgAlertDot, trackColor = HgAlertBg)
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                    ChartLegendDot(HgAlertDot, "Primary crack")
                    ChartLegendDot(HgGold, "Hairline branch")
                }
            }
            SampleDataBanner()
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                HgPrimaryButton(text = "Damage map", onClick = onOpenDamageMap, modifier = Modifier.weight(1f))
                HgSecondaryButton(text = "2030 Forecast", onClick = onOpenForecast, modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun ErosionDetectionResultsScreen(
    monument: Monument,
    zones: List<DataPoint>,
    onBack: () -> Unit,
    onOpenEnvironment: () -> Unit,
    onOpenRestoration: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Erosion detection", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("SURFACE WEAR PREVIEW")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Erosion detection results", style = MaterialTheme.typography.displaySmall)
                Text(
                    "${monument.name} · Sandstone weathering profile",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
                    .clip(RoundedCornerShape(16.dp))
            ) {
                Image(
                    painter = painterResource(id = monument.heroImageRes),
                    contentDescription = "Erosion heatmap preview",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Canvas(modifier = Modifier.fillMaxSize()) {
                    drawRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color.Transparent, HgGold.copy(alpha = 0.25f), HgAlertDot.copy(alpha = 0.42f)),
                            startY = size.height * 0.35f
                        )
                    )
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                HeritageCard(modifier = Modifier.weight(1f)) {
                    EyebrowLabel("Surface loss")
                    Text("18.6%", style = MaterialTheme.typography.headlineMedium, color = HgBronze)
                    Text("Lower plinth", style = MaterialTheme.typography.bodySmall, color = HgSlate)
                }
                HeritageCard(modifier = Modifier.weight(1f)) {
                    EyebrowLabel("Annual rate")
                    Text("+1.8%", style = MaterialTheme.typography.headlineMedium)
                    Text("Sample est.", style = MaterialTheme.typography.bodySmall, color = HgSlate)
                }
            }
            HeritageCard {
                Text("Affected area by elevation (%)", style = MaterialTheme.typography.titleSmall)
                Spacer(modifier = Modifier.height(10.dp))
                HeritageBarChart(points = zones, barColor = HgGold, trackColor = HgWarningBg, unit = "%")
            }
            SampleDataBanner()
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                HgPrimaryButton(text = "Restoration", onClick = onOpenRestoration, modifier = Modifier.weight(1f))
                HgSecondaryButton(text = "Environment", onClick = onOpenEnvironment, modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun InspectionSavedScreen(
    monument: Monument,
    onBack: () -> Unit,
    onGenerate3D: () -> Unit,
    onViewReport: () -> Unit,
    onGoToTwin: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Inspection saved", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(74.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(HgStableBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.VerifiedUser,
                    contentDescription = "Saved",
                    tint = HgStableDot,
                    modifier = Modifier.size(38.dp)
                )
            }
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "Inspection saved",
                style = MaterialTheme.typography.displaySmall,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Surface observations for ${monument.name} have been added to the sample session timeline.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(28.dp))
            HgPrimaryButton(
                text = "Generate 3D model",
                icon = Icons.Rounded.ViewInAr,
                onClick = onGenerate3D
            )
            Spacer(modifier = Modifier.height(10.dp))
            HgSecondaryButton(
                text = "View inspection report",
                onClick = onViewReport
            )
            Spacer(modifier = Modifier.height(10.dp))
            HgSecondaryButton(
                text = "Go to digital twin",
                onClick = onGoToTwin
            )
            Spacer(modifier = Modifier.height(18.dp))
            Surface(shape = RoundedCornerShape(999.dp), color = HgStableBg) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = HgStableText, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Local preview record updated", style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.2.sp), color = HgStableText)
                }
            }
        }
    }
}
