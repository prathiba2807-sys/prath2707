package com.example.heritageguardai.ui.screens.restoration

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Collections
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.TrendingUp
import androidx.compose.material.icons.rounded.Upload
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.heritageguardai.model.ConditionStatus
import com.example.heritageguardai.model.MaintenanceTask
import com.example.heritageguardai.model.Monument
import com.example.heritageguardai.model.ReportItem
import com.example.heritageguardai.ui.components.ConditionPill
import com.example.heritageguardai.ui.components.DashedUploadCard
import com.example.heritageguardai.ui.components.EyebrowLabel
import com.example.heritageguardai.ui.components.HeritageCard
import com.example.heritageguardai.ui.components.HeritageTopBar
import com.example.heritageguardai.ui.components.HgPrimaryButton
import com.example.heritageguardai.ui.components.HgSecondaryButton
import com.example.heritageguardai.ui.components.MenuRowCard
import com.example.heritageguardai.ui.components.MonumentImageBanner
import com.example.heritageguardai.ui.components.SampleDataBanner
import com.example.heritageguardai.ui.theme.HgAlertBg
import com.example.heritageguardai.ui.theme.HgAlertText
import com.example.heritageguardai.ui.theme.HgBorder
import com.example.heritageguardai.ui.theme.HgBronze
import com.example.heritageguardai.ui.theme.HgGold
import com.example.heritageguardai.ui.theme.HgGoldSoft
import com.example.heritageguardai.ui.theme.HgInk
import com.example.heritageguardai.ui.theme.HgSandBackdrop
import com.example.heritageguardai.ui.theme.HgSlate
import com.example.heritageguardai.ui.theme.HgStableBg
import com.example.heritageguardai.ui.theme.HgStableDot
import com.example.heritageguardai.ui.theme.HgStableText
import com.example.heritageguardai.ui.theme.HgWarningBg
import com.example.heritageguardai.ui.theme.HgWarningText

@Composable
fun RestorationStudioScreen(
    monument: Monument,
    referenceCount: Int,
    onBack: () -> Unit,
    onOpenReferences: () -> Unit,
    onPreviewProposal: (String) -> Unit,
    onOpenMaintenance: () -> Unit
) {
    val regions = listOf("Upper torso", "Lower plinth", "Left arm & wrist", "Crown & halo")
    var selectedRegion by remember { mutableStateOf(regions.first()) }
    var dropdownOpen by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "AI restoration studio", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("RESTORATION STUDIO")
                Spacer(modifier = Modifier.height(4.dp))
                Text("AI restoration studio", style = MaterialTheme.typography.displaySmall)
                Text(
                    "Plan a non-destructive recommendation proposal for ${monument.name}.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(205.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(HgSandBackdrop)
                    .border(1.dp, HgBorder, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = monument.isolatedImageRes),
                    contentDescription = monument.name,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.fillMaxSize().padding(12.dp)
                )
            }
            Text("Select restoration region", style = MaterialTheme.typography.titleSmall)
            Box {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { dropdownOpen = true },
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(selectedRegion, style = MaterialTheme.typography.bodyMedium)
                        Text("Change", style = MaterialTheme.typography.labelMedium, color = HgBronze)
                    }
                }
                DropdownMenu(expanded = dropdownOpen, onDismissRequest = { dropdownOpen = false }) {
                    regions.forEach { region ->
                        DropdownMenuItem(
                            text = { Text(region) },
                            onClick = {
                                selectedRegion = region
                                dropdownOpen = false
                            }
                        )
                    }
                }
            }
            MenuRowCard(
                title = "Historical references",
                subtitle = "$referenceCount reference image(s) added",
                icon = Icons.Rounded.Collections,
                onClick = onOpenReferences
            )
            HeritageCard(containerColor = HgWarningBg.copy(alpha = 0.7f), borderColor = HgGold.copy(alpha = 0.4f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.WarningAmber, contentDescription = null, tint = HgWarningText, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Conservation review required", style = MaterialTheme.typography.titleSmall, color = HgWarningText)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "AI-generated reconstructions are proposed concepts only — never alter original geometry without specialist approval.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            HgPrimaryButton(
                text = "Preview reconstruction",
                icon = Icons.Rounded.AutoFixHigh,
                onClick = { onPreviewProposal(selectedRegion) }
            )
            HgSecondaryButton(
                text = "Open maintenance planning",
                icon = Icons.Rounded.Schedule,
                onClick = onOpenMaintenance
            )
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun HistoricalReferencesScreen(
    referenceCount: Int,
    onAddReference: () -> Unit,
    onDone: () -> Unit,
    onBack: () -> Unit
) {
    var localCount by remember { mutableIntStateOf(referenceCount) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Historical references", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("RESTORATION STUDIO")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Historical references", style = MaterialTheme.typography.displaySmall)
                Text(
                    "Add archival photos, measured drawings or documented details.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            DashedUploadCard(
                title = "Upload reference images",
                subtitle = "$localCount item(s) attached in preview",
                icon = Icons.Rounded.Upload,
                height = 140.dp,
                onClick = {
                    localCount++
                    onAddReference()
                }
            )
            HeritageCard(containerColor = HgGoldSoft.copy(alpha = 0.55f), borderColor = HgGold.copy(alpha = 0.3f)) {
                Text(
                    text = if (localCount == 0) "No references added" else "$localCount archival reference(s) attached",
                    style = MaterialTheme.typography.titleSmall
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "References help conservation specialists distinguish documented carved form from inferred visual detail.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            HgPrimaryButton(text = "Done", icon = Icons.Rounded.Check, onClick = onDone)
        }
    }
}

@Composable
fun RestorationProposalScreen(
    monument: Monument,
    region: String,
    referenceCount: Int,
    onBack: () -> Unit,
    onSaveProposal: () -> Unit,
    onReviewReferences: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Restoration proposal", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("RESTORATION STUDIO")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Restoration proposal", style = MaterialTheme.typography.displaySmall)
                Text("${monument.name} · $region", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(195.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(HgSandBackdrop)
                            .border(1.dp, HgBorder, RoundedCornerShape(14.dp))
                    ) {
                        Image(
                            painter = painterResource(id = monument.isolatedImageRes),
                            contentDescription = "Original damage",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.fillMaxSize().padding(8.dp)
                        )
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            drawCircle(Color(0xFFC14937).copy(alpha = 0.35f), 20.dp.toPx(), Offset(size.width * 0.5f, size.height * 0.38f))
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Original damage", style = MaterialTheme.typography.labelMedium, color = HgSlate)
                }
                Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(195.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(HgSandBackdrop)
                            .border(1.dp, HgStableDot.copy(alpha = 0.5f), RoundedCornerShape(14.dp))
                    ) {
                        Image(
                            painter = painterResource(id = monument.isolatedImageRes),
                            contentDescription = "Proposed restoration",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.fillMaxSize().padding(8.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Proposed restoration", style = MaterialTheme.typography.labelMedium, color = HgStableText)
                }
            }
            HeritageCard {
                Text("Proposed surface edit", style = MaterialTheme.typography.titleSmall)
                Text(
                    "$referenceCount reference(s) attached · Concept preview only (non-destructive).",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            HeritageCard(containerColor = HgWarningBg.copy(alpha = 0.72f), borderColor = HgGold.copy(alpha = 0.45f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.VerifiedUser, contentDescription = null, tint = HgWarningText, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Not historically verified", style = MaterialTheme.typography.titleSmall, color = HgWarningText)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "An illustrative concept preview only. Confirm geometry and mortar chemistry with a conservation specialist before any intervention.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            HgPrimaryButton(text = "Save proposed reconstruction", icon = Icons.Rounded.Check, onClick = onSaveProposal)
            HgSecondaryButton(text = "Review references", icon = Icons.Rounded.Collections, onClick = onReviewReferences)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun MaintenancePlanningScreen(
    tasks: List<MaintenanceTask>,
    onToggleTask: (String) -> Unit,
    onBack: () -> Unit
) {
    val completedCount = tasks.count { it.completed }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Maintenance planning", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("CONSERVATION SCHEDULE")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Maintenance planning", style = MaterialTheme.typography.displaySmall)
                Text(
                    "Prioritized field tasks & seasonal preservation checklist.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                HeritageCard(modifier = Modifier.weight(1f)) {
                    EyebrowLabel("Open tasks")
                    Text("${tasks.size - completedCount}", style = MaterialTheme.typography.headlineMedium, color = HgAlertText)
                }
                HeritageCard(modifier = Modifier.weight(1f)) {
                    EyebrowLabel("Completed")
                    Text("$completedCount", style = MaterialTheme.typography.headlineMedium, color = HgStableText)
                }
            }
            tasks.forEach { task ->
                HeritageCard(
                    onClick = { onToggleTask(task.id) },
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = task.completed,
                            onCheckedChange = { onToggleTask(task.id) },
                            colors = CheckboxDefaults.colors(checkedColor = HgGold, checkmarkColor = HgInk)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = task.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = if (task.completed) HgSlate else MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${task.monumentName} · Due ${task.dueDate} · ${task.assignee}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        ConditionPill(if (task.completed) ConditionStatus.STABLE else task.priority)
                    }
                }
            }
            SampleDataBanner()
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun ReportsAndDownloadsScreen(
    monument: Monument,
    reports: List<ReportItem>,
    onBack: () -> Unit,
    onExportPdf: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Inspection report", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("DOCUMENTATION")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Inspection report", style = MaterialTheme.typography.displaySmall)
                Text(
                    "${monument.name} · ${monument.lastInspection}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            MonumentImageBanner(
                imageRes = monument.heroImageRes,
                contentDescription = monument.name,
                height = 165.dp,
                badge = { ConditionPill(monument.condition) }
            )
            MenuRowCard(monument.location, "${monument.material} · ${monument.period}", Icons.Rounded.LocationOn, onClick = {})
            MenuRowCard("AI damage analysis", "4 detected feature types · ${monument.crackWidthMm} mm max crack", Icons.Rounded.WarningAmber, HgAlertBg, HgAlertText, onClick = {})
            MenuRowCard("Inspection history", "4 archived baseline & survey records", Icons.Rounded.History, onClick = {})
            MenuRowCard("2030 prediction", "4.1 mm estimated crack width (sample)", Icons.Rounded.TrendingUp, onClick = {})
            MenuRowCard("3D model reference", "Digital twin photogrammetry preview", Icons.Rounded.ViewInAr, onClick = {})
            HgPrimaryButton(
                text = "Export PDF report",
                icon = Icons.Rounded.Download,
                onClick = { onExportPdf("${monument.name} Condition Report (PDF)") }
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text("Reports & downloads", style = MaterialTheme.typography.titleMedium)
            reports.forEach { report ->
                MenuRowCard(
                    title = report.title,
                    subtitle = "${report.monumentName} · ${report.date} · ${report.format} (${report.sizeMb})",
                    icon = Icons.Rounded.Description,
                    trailing = {
                        Surface(shape = RoundedCornerShape(8.dp), color = HgGoldSoft) {
                            Text(
                                report.format,
                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, letterSpacing = 0.2.sp, fontWeight = FontWeight.Bold),
                                color = HgBronze,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    },
                    onClick = { onExportPdf("${report.title} (${report.format})") }
                )
            }
            SampleDataBanner("Export actions show a frontend preview confirmation; no remote file server is attached.")
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}
