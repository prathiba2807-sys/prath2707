package com.example.heritageguardai.ui.screens.workspace

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AddAPhoto
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material.icons.rounded.CenterFocusStrong
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.heritageguardai.model.ConditionStatus
import com.example.heritageguardai.model.InspectionEntry
import com.example.heritageguardai.model.Monument
import com.example.heritageguardai.ui.components.ConditionPill
import com.example.heritageguardai.ui.components.DashedUploadCard
import com.example.heritageguardai.ui.components.EmptyStateView
import com.example.heritageguardai.ui.components.EyebrowLabel
import com.example.heritageguardai.ui.components.HeritageCard
import com.example.heritageguardai.ui.components.HeritageTopBar
import com.example.heritageguardai.ui.components.HgPrimaryButton
import com.example.heritageguardai.ui.components.HgSecondaryButton
import com.example.heritageguardai.ui.components.HgTextField
import com.example.heritageguardai.ui.components.HomeBrandBar
import com.example.heritageguardai.ui.components.IconBadgeBox
import com.example.heritageguardai.ui.components.KpiTile
import com.example.heritageguardai.ui.components.MenuRowCard
import com.example.heritageguardai.ui.components.MonumentImageBanner
import com.example.heritageguardai.ui.components.QuickActionTile
import com.example.heritageguardai.ui.components.SampleDataBanner
import com.example.heritageguardai.ui.components.SmallSquareIconButton
import com.example.heritageguardai.ui.theme.HgAlertBg
import com.example.heritageguardai.ui.theme.HgAlertText
import com.example.heritageguardai.ui.theme.HgBorder
import com.example.heritageguardai.ui.theme.HgBronze
import com.example.heritageguardai.ui.theme.HgGold
import com.example.heritageguardai.ui.theme.HgGoldSoft
import com.example.heritageguardai.ui.theme.HgInk
import com.example.heritageguardai.ui.theme.HgSlate
import com.example.heritageguardai.ui.theme.HgStableBg
import com.example.heritageguardai.ui.theme.HgStableText

@Composable
fun HomeDashboardScreen(
    monuments: List<Monument>,
    inspections: List<InspectionEntry>,
    unreadAlerts: Int,
    onOpenNotifications: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenMonument: (Monument) -> Unit,
    onOpenGallery: () -> Unit,
    onOpenRegister: () -> Unit,
    onOpenScan: () -> Unit,
    onOpenTwin: () -> Unit,
    onOpenReports: () -> Unit,
    onOpenEnvironment: () -> Unit,
    onOpenPredictive: () -> Unit,
    onOpenMaintenance: () -> Unit,
    onOpenTimeline: () -> Unit
) {
    val featured = monuments.firstOrNull() ?: monuments.first()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HomeBrandBar(
            unreadCount = unreadAlerts,
            onNotificationsClick = onOpenNotifications,
            onProfileClick = onOpenProfile
        )
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Greeting with the motto
            item {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        EyebrowLabel("PRESERVATION WORKSPACE")
                        com.example.heritageguardai.ui.components.DemoDataBadge(text = "Demonstration data")
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Hello, Ananya.",
                        style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Preserving the Past, Predicting the Future",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Medium,
                            color = com.example.heritageguardai.ui.theme.HgAntiqueGold
                        )
                    )
                }
            }

            // 2. Hero monument banner with health score ring and "Scan now" button
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(210.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .clickable { onOpenMonument(featured) }
                ) {
                    Image(
                        painter = painterResource(id = featured.heroImageRes),
                        contentDescription = featured.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, com.example.heritageguardai.ui.theme.HgMidnightNavy.copy(alpha = 0.9f)),
                                    startY = 100f
                                )
                            )
                    )
                    Row(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = com.example.heritageguardai.ui.theme.HgAntiqueGold
                            ) {
                                Text(
                                    text = "FEATURED SITE",
                                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, letterSpacing = 1.sp),
                                    color = com.example.heritageguardai.ui.theme.HgMidnightNavy,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = featured.name,
                                style = MaterialTheme.typography.titleLarge.copy(color = Color.White, fontWeight = FontWeight.Bold)
                            )
                            Text(
                                text = featured.location,
                                style = MaterialTheme.typography.bodySmall.copy(color = Color.White.copy(alpha = 0.85f))
                            )
                        }
                        
                        // Health score ring & Scan now button
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            com.example.heritageguardai.ui.components.ProgressRing(
                                progress = 0.94f,
                                label = "94%",
                                color = com.example.heritageguardai.ui.theme.HgEmerald
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Surface(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable(onClick = onOpenScan),
                                color = com.example.heritageguardai.ui.theme.HgAntiqueGold,
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.CenterFocusStrong,
                                        contentDescription = null,
                                        tint = com.example.heritageguardai.ui.theme.HgMidnightNavy,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = "Scan now",
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                        color = com.example.heritageguardai.ui.theme.HgMidnightNavy
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 3. Four quick-action cards
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    com.example.heritageguardai.ui.components.SectionHeader(title = "Quick actions")
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        QuickActionTile(
                            title = "AI Scan",
                            icon = Icons.Rounded.CenterFocusStrong,
                            onClick = onOpenScan,
                            modifier = Modifier.weight(1f)
                        )
                        QuickActionTile(
                            title = "3D Digital Twin",
                            icon = Icons.Rounded.ViewInAr,
                            onClick = onOpenTwin,
                            modifier = Modifier.weight(1f)
                        )
                        QuickActionTile(
                            title = "Environment",
                            icon = Icons.Rounded.WbSunny,
                            onClick = onOpenEnvironment,
                            modifier = Modifier.weight(1f)
                        )
                        QuickActionTile(
                            title = "Maintenance",
                            icon = Icons.Rounded.Schedule,
                            onClick = onOpenMaintenance,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // 4. Three animated status cards
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    com.example.heritageguardai.ui.components.SectionHeader(title = "System status")
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        com.example.heritageguardai.ui.components.GlassCard(modifier = Modifier.weight(1f)) {
                            Column {
                                Text(
                                    text = "Active Monitors",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = HgSlate
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "12 Sites",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = com.example.heritageguardai.ui.theme.HgEmerald
                                )
                            }
                        }
                        com.example.heritageguardai.ui.components.GlassCard(modifier = Modifier.weight(1f)) {
                            Column {
                                Text(
                                    text = "Critical Alerts",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = HgSlate
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "$unreadAlerts Active",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = HgAlertText
                                )
                            }
                        }
                        com.example.heritageguardai.ui.components.GlassCard(modifier = Modifier.weight(1f)) {
                            Column {
                                Text(
                                    text = "Env. Index",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = HgSlate
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Optimal",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = com.example.heritageguardai.ui.theme.HgCyan
                                )
                            }
                        }
                    }
                }
            }

            // 5. One priority alert card
            item {
                com.example.heritageguardai.ui.components.GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = HgAlertBg.copy(alpha = 0.5f),
                    borderColor = HgAlertText.copy(alpha = 0.3f),
                    onClick = onOpenNotifications
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .clip(CircleShape)
                                    .background(HgAlertText),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.ErrorOutline,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            Column {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "Priority Alert",
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                        color = HgAlertText
                                    )
                                    com.example.heritageguardai.ui.components.DemoDataBadge(text = "Demonstration data")
                                }
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "Micro-crack propagation detected on Temple East Wing.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                        Icon(
                            imageVector = Icons.Rounded.ChevronRight,
                            contentDescription = null,
                            tint = HgAlertText
                        )
                    }
                }
            }

            // 6. Swipeable monument carousel
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    com.example.heritageguardai.ui.components.SectionHeader(
                        title = "Monitored monuments",
                        actionText = "View all",
                        onActionClick = onOpenGallery
                    )
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(horizontal = 2.dp)
                    ) {
                        items(monuments) { monument ->
                            Box(
                                modifier = Modifier
                                    .width(220.dp)
                                    .height(150.dp)
                                    .clip(RoundedCornerShape(18.dp))
                                    .clickable { onOpenMonument(monument) }
                            ) {
                                Image(
                                    painter = painterResource(id = monument.heroImageRes),
                                    contentDescription = monument.name,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            Brush.verticalGradient(
                                                colors = listOf(Color.Transparent, com.example.heritageguardai.ui.theme.HgMidnightNavy.copy(alpha = 0.88f)),
                                                startY = 60f
                                            )
                                        )
                                )
                                Column(
                                    modifier = Modifier
                                        .align(Alignment.BottomStart)
                                        .padding(12.dp)
                                ) {
                                    Text(
                                        text = monument.name,
                                        style = MaterialTheme.typography.titleSmall.copy(color = Color.White, fontWeight = FontWeight.Bold),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = monument.location,
                                            style = MaterialTheme.typography.bodySmall.copy(color = Color.White.copy(alpha = 0.8f)),
                                            maxLines = 1,
                                            modifier = Modifier.weight(1f)
                                        )
                                        com.example.heritageguardai.ui.components.StatusIndicator(severity = monument.condition.label)
                                    }
                                }
                            }
                        }
                    }
                }
            }
            
            item {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun HubPillCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    HeritageCard(
        onClick = onClick,
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
        modifier = Modifier.width(184.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconBadgeBox(icon = icon, size = 32.dp)
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(text = title, style = MaterialTheme.typography.titleSmall, maxLines = 1)
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun SculptureLibraryScreen(
    monuments: List<Monument>,
    selectedMaterial: String,
    selectedCondition: ConditionStatus?,
    onBack: () -> Unit,
    onOpenFilters: () -> Unit,
    onOpenEmptyState: () -> Unit,
    onOpenRegister: () -> Unit,
    onOpenMonument: (Monument) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    val filtered = monuments.filter { m ->
        val matchesQuery = searchQuery.isBlank() ||
            m.name.contains(searchQuery, ignoreCase = true) ||
            m.location.contains(searchQuery, ignoreCase = true) ||
            m.material.contains(searchQuery, ignoreCase = true)
        val matchesMat = selectedMaterial == "All materials" ||
            m.material.equals(selectedMaterial, ignoreCase = true)
        val matchesCond = selectedCondition == null || m.condition == selectedCondition
        matchesQuery && matchesMat && matchesCond
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(
            title = "Sculpture library",
            onBack = onBack,
            trailingIcon = Icons.Rounded.Tune,
            onTrailingClick = onOpenFilters
        )
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Column {
                    EyebrowLabel("COLLECTION")
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Sculpture library",
                        style = MaterialTheme.typography.displaySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Track, scan and monitor your heritage assets.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Search sculptures or sites", style = MaterialTheme.typography.bodyMedium, color = HgSlate) },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = HgSlate) },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                            focusedBorderColor = HgGold,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline
                        ),
                        modifier = Modifier.weight(1f)
                    )
                    SmallSquareIconButton(
                        icon = Icons.Rounded.Tune,
                        contentDescription = "Filters",
                        size = 50.dp,
                        containerColor = if (selectedMaterial != "All materials" || selectedCondition != null) HgGoldSoft else MaterialTheme.colorScheme.surface,
                        tint = if (selectedMaterial != "All materials" || selectedCondition != null) HgBronze else MaterialTheme.colorScheme.onSurface,
                        onClick = onOpenFilters
                    )
                }
            }

            if (selectedMaterial != "All materials" || selectedCondition != null) {
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        if (selectedMaterial != "All materials") {
                            Surface(shape = RoundedCornerShape(999.dp), color = HgGoldSoft) {
                                Text(
                                    text = selectedMaterial,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = HgBronze,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }
                        selectedCondition?.let { ConditionPill(it) }
                    }
                }
            }

            if (filtered.isEmpty()) {
                item {
                    EmptyStateView(
                        title = "No matching sculptures",
                        message = "Adjust your search or filters, or register a new heritage asset.",
                        icon = Icons.Rounded.Inventory2,
                        actionLabel = "Register sculpture",
                        onAction = onOpenRegister
                    )
                }
            } else {
                items(filtered, key = { it.id }) { monument ->
                    HeritageCard(
                        onClick = { onOpenMonument(monument) },
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Image(
                            painter = painterResource(id = monument.heroImageRes),
                            contentDescription = monument.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(145.dp)
                                .clip(RoundedCornerShape(topStart = 14.dp, topEnd = 14.dp))
                        )
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = monument.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                ConditionPill(monument.condition)
                            }
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = monument.location,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "${monument.material} · ${monument.period}",
                                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.2.sp),
                                color = HgBronze,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(4.dp))
                HgPrimaryButton(
                    text = "Register sculpture",
                    icon = Icons.Rounded.Add,
                    onClick = onOpenRegister
                )
                Spacer(modifier = Modifier.height(8.dp))
                HgSecondaryButton(
                    text = "Preview empty library state",
                    onClick = onOpenEmptyState
                )
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
fun LibraryFiltersScreen(
    currentMaterial: String,
    currentCondition: ConditionStatus?,
    onApply: (String, ConditionStatus?) -> Unit,
    onBack: () -> Unit
) {
    val materials = listOf("All materials", "Sandstone", "Granite", "Marble", "Bronze")
    var selectedMat by remember { mutableStateOf(currentMaterial) }
    var selectedCond by remember { mutableStateOf(currentCondition) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Library filters", onBack = onBack, trailingIcon = null)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = "Library filters",
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "Narrow the collection by material and condition.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text("Material", style = MaterialTheme.typography.titleSmall)
            Spacer(modifier = Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                materials.forEach { mat ->
                    val isSelected = selectedMat == mat
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { selectedMat = mat },
                        shape = RoundedCornerShape(12.dp),
                        color = if (isSelected) HgGoldSoft else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, if (isSelected) HgGold else MaterialTheme.colorScheme.outline)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = mat,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                                ),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (isSelected) {
                                Icon(Icons.Rounded.Check, contentDescription = null, tint = HgBronze, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(22.dp))
            Text("Condition", style = MaterialTheme.typography.titleSmall)
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = selectedCond == null,
                    onClick = { selectedCond = null },
                    label = { Text("Any condition") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = HgGold,
                        selectedLabelColor = HgInk
                    )
                )
                listOf(ConditionStatus.STABLE, ConditionStatus.MODERATE, ConditionStatus.WATCH).forEach { cond ->
                    FilterChip(
                        selected = selectedCond == cond,
                        onClick = { selectedCond = cond },
                        label = { Text(cond.label) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = HgGold,
                            selectedLabelColor = HgInk
                        )
                    )
                }
            }
            Spacer(modifier = Modifier.height(28.dp))
            HgPrimaryButton(
                text = "Apply filters",
                onClick = { onApply(selectedMat, selectedCond) }
            )
            Spacer(modifier = Modifier.height(10.dp))
            HgSecondaryButton(
                text = "Reset filters",
                onClick = {
                    selectedMat = "All materials"
                    selectedCond = null
                }
            )
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun EmptyLibraryScreen(
    onBack: () -> Unit,
    onRegister: () -> Unit,
    onShowLibrary: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Empty library", onBack = onBack, trailingIcon = null)
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column {
                EyebrowLabel("COLLECTION")
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Sculpture library",
                    style = MaterialTheme.typography.displaySmall
                )
                Text(
                    text = "Track, scan and monitor your heritage assets.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            OutlinedTextField(
                value = "",
                onValueChange = {},
                enabled = false,
                placeholder = { Text("Search sculptures", color = HgSlate) },
                leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = HgSlate) },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )
            EmptyStateView(
                title = "No sculptures yet",
                message = "Register your first sculpture to start a conservation record and digital twin.",
                icon = Icons.Rounded.AccountBalance,
                actionLabel = "Register sculpture",
                onAction = onRegister
            )
            HgSecondaryButton(
                text = "Load sample sculptures",
                onClick = onShowLibrary
            )
        }
    }
}

@Composable
fun RegisterSculptureScreen(
    onBack: () -> Unit,
    onSave: (name: String, location: String, material: String, period: String, description: String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var material by remember { mutableStateOf("Sandstone") }
    var age by remember { mutableStateOf("") }
    var period by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var showMaterialMenu by remember { mutableStateOf(false) }
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }

    val picker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri -> selectedImageUri = uri }

    val materials = listOf("Sandstone", "Granite", "Marble", "Bronze", "Terracotta")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Register sculpture", onBack = onBack, trailingIcon = null)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                Text("Register sculpture", style = MaterialTheme.typography.displaySmall)
                Text(
                    "Create a conservation record for a heritage asset.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            DashedUploadCard(
                title = if (selectedImageUri != null) "Photograph selected ✓" else "Upload sculpture photograph",
                subtitle = if (selectedImageUri != null) selectedImageUri.toString().takeLast(36) else "Choose from Android gallery (JPEG / PNG)",
                icon = Icons.Rounded.AddAPhoto,
                onClick = {
                    picker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                }
            )
            HgTextField(
                value = name,
                onValueChange = { name = it },
                label = "Sculpture name",
                placeholder = "e.g. Temple Guardian"
            )
            HgTextField(
                value = location,
                onValueChange = { location = it },
                label = "Location",
                placeholder = "City, state or heritage site"
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Material",
                        style = MaterialTheme.typography.titleSmall,
                        modifier = Modifier.padding(bottom = 6.dp)
                    )
                    Box {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .clickable { showMaterialMenu = true },
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(material, style = MaterialTheme.typography.bodyMedium)
                                Icon(Icons.Rounded.Tune, contentDescription = null, tint = HgSlate, modifier = Modifier.size(16.dp))
                            }
                        }
                        DropdownMenu(
                            expanded = showMaterialMenu,
                            onDismissRequest = { showMaterialMenu = false }
                        ) {
                            materials.forEach { m ->
                                DropdownMenuItem(
                                    text = { Text(m) },
                                    onClick = {
                                        material = m
                                        showMaterialMenu = false
                                    }
                                )
                            }
                        }
                    }
                }
                HgTextField(
                    value = age,
                    onValueChange = { age = it },
                    label = "Approximate age",
                    placeholder = "e.g. 11th century",
                    modifier = Modifier.weight(1f)
                )
            }
            HgTextField(
                value = period,
                onValueChange = { period = it },
                label = "Historical period",
                placeholder = "e.g. Chandela Dynasty"
            )
            HgTextField(
                value = description,
                onValueChange = { description = it },
                label = "Description",
                placeholder = "Add conservation notes...",
                singleLine = false,
                minLines = 3
            )
            Spacer(modifier = Modifier.height(6.dp))
            HgPrimaryButton(
                text = "Save sculpture",
                icon = Icons.Rounded.Check,
                onClick = {
                    onSave(
                        name.ifBlank { "Carved Yakshi Relief" },
                        location.ifBlank { "Khajuraho, Madhya Pradesh" },
                        material,
                        period.ifBlank { "11th century" },
                        description.ifBlank { "New sample heritage entry registered locally for UI demonstration." }
                    )
                }
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun MonumentDetailsScreen(
    monument: Monument,
    latestInspection: InspectionEntry,
    onBack: () -> Unit,
    onStartScan: () -> Unit,
    onOpen3DModel: () -> Unit,
    onOpenDigitalTwin: () -> Unit,
    onOpenForecast: () -> Unit,
    onOpenTimeline: () -> Unit,
    onOpenInfo: () -> Unit,
    onOpenReports: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Sculpture details", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            MonumentImageBanner(
                imageRes = monument.heroImageRes,
                contentDescription = monument.name,
                height = 195.dp,
                badge = { ConditionPill(monument.condition) }
            )
            Column {
                Text(monument.name, style = MaterialTheme.typography.displaySmall)
                Spacer(modifier = Modifier.height(3.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.LocationOn, contentDescription = null, tint = HgBronze, modifier = Modifier.size(15.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        monument.location,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                HeritageCard(modifier = Modifier.weight(1f), contentPadding = PaddingValues(12.dp)) {
                    EyebrowLabel("Material")
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(monument.material, style = MaterialTheme.typography.titleSmall)
                }
                HeritageCard(modifier = Modifier.weight(1f), contentPadding = PaddingValues(12.dp)) {
                    EyebrowLabel("Historical period")
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(monument.period, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
            }
            Text(
                text = monument.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                HgPrimaryButton(
                    text = "Start AI scan",
                    icon = Icons.Rounded.CenterFocusStrong,
                    onClick = onStartScan,
                    modifier = Modifier.weight(1f)
                )
                HgSecondaryButton(
                    text = "Open 3D model",
                    icon = Icons.Rounded.ViewInAr,
                    onClick = onOpen3DModel,
                    modifier = Modifier.weight(1f)
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Inspection history", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Timeline",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = HgBronze,
                    modifier = Modifier.clickable(onClick = onOpenTimeline)
                )
            }
            MenuRowCard(
                title = latestInspection.title,
                subtitle = "${latestInspection.date} · ${latestInspection.summary}",
                icon = Icons.Rounded.History,
                onClick = onOpenTimeline
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                HgSecondaryButton(text = "Digital twin", onClick = onOpenDigitalTwin, modifier = Modifier.weight(1f))
                HgSecondaryButton(text = "Forecast", onClick = onOpenForecast, modifier = Modifier.weight(1f))
            }
            MenuRowCard(
                title = "Monument information",
                subtitle = "Architecture, dimensions, UNESCO/ASI status & coordinates",
                icon = Icons.Rounded.Info,
                onClick = onOpenInfo
            )
            MenuRowCard(
                title = "Inspection reports",
                subtitle = "Export sample condition assessment PDF",
                icon = Icons.Rounded.Description,
                onClick = onOpenReports
            )
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun MonumentInformationScreen(
    monument: Monument,
    onBack: () -> Unit,
    onOpen3DMonument: () -> Unit,
    onOpenEnvironment: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Monument information", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EyebrowLabel("ARCHITECTURAL DOSSIER")
            Text(monument.name, style = MaterialTheme.typography.displaySmall)
            MonumentImageBanner(
                imageRes = monument.heroImageRes,
                contentDescription = monument.name,
                height = 180.dp,
                badge = {
                    Surface(shape = RoundedCornerShape(999.dp), color = HgStableBg) {
                        Text(
                            monument.age,
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, letterSpacing = 0.2.sp),
                            color = HgStableText,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            )
            HeritageCard(verticalPadding = false) {
                InfoRow("Site location", monument.location)
                InfoRow("Material composition", monument.material)
                InfoRow("Historical era", monument.period)
                InfoRow("Architectural style", monument.architecturalStyle)
                InfoRow("Dimensions", monument.dimensions)
                InfoRow("Coordinates", monument.coordinates)
                InfoRow("Protection status", monument.conservationStatus, isLast = true)
            }
            HeritageCard {
                Text("Historical context", style = MaterialTheme.typography.titleSmall)
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    monument.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                HgPrimaryButton(
                    text = "3D Monument View",
                    icon = Icons.Rounded.ViewInAr,
                    onClick = onOpen3DMonument,
                    modifier = Modifier.weight(1f)
                )
                HgSecondaryButton(
                    text = "Environment",
                    icon = Icons.Rounded.WbSunny,
                    onClick = onOpenEnvironment,
                    modifier = Modifier.weight(1f)
                )
            }
            SampleDataBanner()
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
private fun HeritageCard(
    verticalPadding: Boolean,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = if (verticalPadding) 14.dp else 4.dp)) {
            content()
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String, isLast: Boolean = false) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 11.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(0.42f)
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(0.58f)
            )
        }
        if (!isLast) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(HgBorder.copy(alpha = 0.7f))
            )
        }
    }
}
