package com.example.heritageguardai.ui.screens.profile

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.automirrored.rounded.HelpOutline
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.NotificationsNone
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.heritageguardai.R
import com.example.heritageguardai.model.ConditionStatus
import com.example.heritageguardai.model.FaqItem
import com.example.heritageguardai.model.NotificationItem
import com.example.heritageguardai.ui.components.EyebrowLabel
import com.example.heritageguardai.ui.components.HeritageCard
import com.example.heritageguardai.ui.components.HeritageTopBar
import com.example.heritageguardai.ui.components.HgPrimaryButton
import com.example.heritageguardai.ui.components.HgSecondaryButton
import com.example.heritageguardai.ui.components.HgTextField
import com.example.heritageguardai.ui.components.MenuRowCard
import com.example.heritageguardai.ui.theme.HgAlertBg
import com.example.heritageguardai.ui.theme.HgAlertDot
import com.example.heritageguardai.ui.theme.HgAlertText
import com.example.heritageguardai.ui.theme.HgBronze
import com.example.heritageguardai.ui.theme.HgGold
import com.example.heritageguardai.ui.theme.HgGoldSoft
import com.example.heritageguardai.ui.theme.HgInk
import com.example.heritageguardai.ui.theme.HgSlate
import com.example.heritageguardai.ui.theme.HgStableBg
import com.example.heritageguardai.ui.theme.HgStableText

@Composable
fun ProfileScreen(
    userName: String,
    userEmail: String,
    unreadCount: Int,
    onBack: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenNotifications: () -> Unit,
    onOpenReports: () -> Unit,
    onOpenHelp: () -> Unit,
    onOpenAbout: () -> Unit,
    onOpenScreenDirectory: () -> Unit,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Your profile", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("YOUR WORKSPACE")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Profile", style = MaterialTheme.typography.displaySmall)
            }
            HeritageCard(contentPadding = PaddingValues(14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(HgGoldSoft)
                            .border(1.dp, HgGold.copy(alpha = 0.4f), RoundedCornerShape(14.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = userName.split(" ").mapNotNull { it.firstOrNull() }.take(2).joinToString("").uppercase(),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = HgBronze
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(userName, style = MaterialTheme.typography.titleMedium)
                        Text(userEmail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(
                            "Conservation Architect · Sample role",
                            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.2.sp),
                            color = HgBronze,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                    }
                }
            }
            MenuRowCard("Account settings", "Profile details, alerts & appearance", Icons.Rounded.Settings, onClick = onOpenSettings)
            MenuRowCard(
                title = "Notifications",
                subtitle = if (unreadCount > 0) "$unreadCount unread surface alerts" else "All caught up",
                icon = Icons.Rounded.NotificationsNone,
                trailing = if (unreadCount > 0) {
                    {
                        Surface(shape = CircleShape, color = HgAlertDot) {
                            Text(
                                "$unreadCount",
                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, letterSpacing = 0.sp),
                                color = androidx.compose.ui.graphics.Color.White,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                    }
                } else null,
                onClick = onOpenNotifications
            )
            MenuRowCard("Inspection reports", "Condition dossiers & PDF previews", Icons.Rounded.Description, onClick = onOpenReports)
            MenuRowCard("All app screens directory", "Jump quickly to any of the 36+ screens", Icons.Rounded.Apps, onClick = onOpenScreenDirectory)
            MenuRowCard("Help and support", "Capture guide & conservation FAQs", Icons.AutoMirrored.Rounded.HelpOutline, onClick = onOpenHelp)
            MenuRowCard("About HeritageGuard AI", "Version, mission & prototype notice", Icons.Rounded.Info, onClick = onOpenAbout)
            Spacer(modifier = Modifier.height(4.dp))
            HgSecondaryButton(
                text = "Log out",
                icon = Icons.AutoMirrored.Rounded.Logout,
                onClick = onLogout
            )
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun SettingsScreen(
    userName: String,
    userEmail: String,
    darkTheme: Boolean,
    onToggleDarkTheme: (Boolean) -> Unit,
    onSaveProfile: (String, String) -> Unit,
    onResetPassword: () -> Unit,
    onBack: () -> Unit
) {
    var name by remember { mutableStateOf(userName) }
    var email by remember { mutableStateOf(userEmail) }
    var damageAlerts by remember { mutableStateOf(true) }
    var offlinePreview by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Account settings", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("PREFERENCES")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Account settings", style = MaterialTheme.typography.displaySmall)
                Text(
                    "Manage your conservation workspace profile.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            HgTextField(value = name, onValueChange = { name = it }, label = "Full name", placeholder = "Ananya Rao")
            HgTextField(value = email, onValueChange = { email = it }, label = "Email address", placeholder = "you@example.com")
            HeritageCard(contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Damage alerts", style = MaterialTheme.typography.titleSmall)
                        Text("In-app notification previews", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(
                        checked = damageAlerts,
                        onCheckedChange = { damageAlerts = it },
                        colors = SwitchDefaults.colors(checkedTrackColor = HgStableText, checkedThumbColor = androidx.compose.ui.graphics.Color.White)
                    )
                }
            }
            HeritageCard(contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.DarkMode, contentDescription = null, tint = HgBronze, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text("Dark theme", style = MaterialTheme.typography.titleSmall)
                            Text("Obsidian & burnished gold mode", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    Switch(
                        checked = darkTheme,
                        onCheckedChange = onToggleDarkTheme,
                        colors = SwitchDefaults.colors(checkedTrackColor = HgGold, checkedThumbColor = HgInk)
                    )
                }
            }
            HeritageCard(contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Offline sample mode", style = MaterialTheme.typography.titleSmall)
                        Text("Keep sample previews cached locally", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Switch(
                        checked = offlinePreview,
                        onCheckedChange = { offlinePreview = it },
                        colors = SwitchDefaults.colors(checkedTrackColor = HgStableText, checkedThumbColor = androidx.compose.ui.graphics.Color.White)
                    )
                }
            }
            HgPrimaryButton(text = "Save settings", icon = Icons.Rounded.Check, onClick = { onSaveProfile(name, email) })
            HgSecondaryButton(text = "Reset password", onClick = onResetPassword)
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun NotificationsScreen(
    notifications: List<NotificationItem>,
    onMarkAllRead: () -> Unit,
    onNotificationClick: (NotificationItem) -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Notifications", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("MONUMENT ACTIVITY")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Notifications", style = MaterialTheme.typography.displaySmall)
                Text(
                    "Surface change alerts and inspection updates.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Recent alerts", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Mark all read",
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = HgBronze,
                    modifier = Modifier.clickable(onClick = onMarkAllRead)
                )
            }
            notifications.forEach { n ->
                val bg = when (n.severity) {
                    ConditionStatus.MODERATE, ConditionStatus.CRITICAL -> HgAlertBg
                    ConditionStatus.STABLE -> HgStableBg
                    ConditionStatus.WATCH -> HgGoldSoft
                }
                val tint = when (n.severity) {
                    ConditionStatus.MODERATE, ConditionStatus.CRITICAL -> HgAlertText
                    ConditionStatus.STABLE -> HgStableText
                    ConditionStatus.WATCH -> HgBronze
                }
                MenuRowCard(
                    title = n.title,
                    subtitle = "${n.detail} · ${n.timeAgo}",
                    icon = Icons.Rounded.WarningAmber,
                    iconBg = bg,
                    iconTint = tint,
                    trailing = if (n.isUnread) {
                        {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(HgAlertDot)
                            )
                        }
                    } else null,
                    onClick = { onNotificationClick(n) }
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun HelpSupportScreen(
    faqs: List<FaqItem>,
    onBack: () -> Unit
) {
    var expandedIndex by remember { mutableStateOf<Int?>(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Help & support", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("CONSERVATION GUIDE")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Help & support", style = MaterialTheme.typography.displaySmall)
                Text(
                    "Guidance for documenting and reviewing heritage assets.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            faqs.forEachIndexed { idx, faq ->
                val expanded = expandedIndex == idx
                HeritageCard(
                    onClick = { expandedIndex = if (expanded) null else idx },
                    contentPadding = PaddingValues(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = faq.question,
                            style = MaterialTheme.typography.titleSmall,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(
                            imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                            contentDescription = null,
                            tint = HgBronze
                        )
                    }
                    AnimatedVisibility(visible = expanded) {
                        Text(
                            text = faq.answer,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun AboutScreen(
    onBack: () -> Unit,
    onReplayOnboarding: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "About HeritageGuard AI", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(HgGold),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.Shield, contentDescription = null, tint = HgInk, modifier = Modifier.size(28.dp))
            }
            Column {
                Text("HeritageGuard AI", style = MaterialTheme.typography.displaySmall)
                Text("Preserving the Past · Protecting the Future", style = MaterialTheme.typography.bodyMedium, color = HgBronze)
            }
            Text(
                "A mobile conservation workspace for documenting historic sculpture surfaces, exploring changes over time, and proposing preventive preservation actions.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Image(
                painter = painterResource(id = R.drawable.img_sculpture_relief),
                contentDescription = "Heritage relief",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(175.dp)
                    .clip(RoundedCornerShape(16.dp))
            )
            HeritageCard(containerColor = HgGoldSoft.copy(alpha = 0.6f), borderColor = HgGold.copy(alpha = 0.35f)) {
                Text("Prototype · v1.0", style = MaterialTheme.typography.titleSmall)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "Sample imagery and data are illustrative. No live AI models, photogrammetry jobs, or remote servers are connected.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            HgSecondaryButton(
                text = "Replay onboarding",
                icon = Icons.Rounded.Refresh,
                onClick = onReplayOnboarding
            )
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}
