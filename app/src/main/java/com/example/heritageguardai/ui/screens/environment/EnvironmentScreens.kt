package com.example.heritageguardai.ui.screens.environment

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Air
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material.icons.rounded.Grain
import androidx.compose.material.icons.rounded.Thermostat
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.heritageguardai.model.ConditionStatus
import com.example.heritageguardai.model.DataPoint
import com.example.heritageguardai.model.ForecastScenario
import com.example.heritageguardai.model.Monument
import com.example.heritageguardai.ui.components.ConditionPill
import com.example.heritageguardai.ui.components.EyebrowLabel
import com.example.heritageguardai.ui.components.HeritageBarChart
import com.example.heritageguardai.ui.components.HeritageCard
import com.example.heritageguardai.ui.components.HeritageLineChart
import com.example.heritageguardai.ui.components.HeritageTopBar
import com.example.heritageguardai.ui.components.HgPrimaryButton
import com.example.heritageguardai.ui.components.HgSecondaryButton
import com.example.heritageguardai.ui.components.KpiTile
import com.example.heritageguardai.ui.components.MenuRowCard
import com.example.heritageguardai.ui.components.SampleDataBanner
import com.example.heritageguardai.ui.components.ScoreRingGauge
import com.example.heritageguardai.ui.theme.HgAlertBg
import com.example.heritageguardai.ui.theme.HgAlertDot
import com.example.heritageguardai.ui.theme.HgAlertText
import com.example.heritageguardai.ui.theme.HgBronze
import com.example.heritageguardai.ui.theme.HgGold
import com.example.heritageguardai.ui.theme.HgGoldSoft
import com.example.heritageguardai.ui.theme.HgInfoBg
import com.example.heritageguardai.ui.theme.HgInfoText
import com.example.heritageguardai.ui.theme.HgInk
import com.example.heritageguardai.ui.theme.HgSlate
import com.example.heritageguardai.ui.theme.HgStableBg
import com.example.heritageguardai.ui.theme.HgStableText
import com.example.heritageguardai.ui.theme.HgWarningBg

@Composable
fun EnvironmentalDashboardScreen(
    monument: Monument,
    humiditySeries: List<DataPoint>,
    onBack: () -> Unit,
    onOpenTemp: () -> Unit,
    onOpenHumidity: () -> Unit,
    onOpenRainfall: () -> Unit,
    onOpenPollution: () -> Unit,
    onOpenPredictive: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Environmental outlook", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("EXPOSURE CONTEXT")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Environmental monitoring", style = MaterialTheme.typography.displaySmall)
                Text(
                    "${monument.location} · Sample seasonal readings",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                KpiTile(
                    value = "${monument.temperatureC}°C",
                    label = "Temperature",
                    icon = Icons.Rounded.Thermostat,
                    modifier = Modifier.weight(1f),
                    onClick = onOpenTemp
                )
                KpiTile(
                    value = "${monument.humidityPercent}%",
                    label = "Humidity",
                    icon = Icons.Rounded.WaterDrop,
                    accentColor = HgInfoText,
                    iconBg = HgInfoBg,
                    modifier = Modifier.weight(1f),
                    onClick = onOpenHumidity
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                KpiTile(
                    value = "${monument.rainfallMm.toInt()} mm",
                    label = "Rainfall (mo)",
                    icon = Icons.Rounded.Grain,
                    accentColor = HgInfoText,
                    iconBg = HgInfoBg,
                    modifier = Modifier.weight(1f),
                    onClick = onOpenRainfall
                )
                KpiTile(
                    value = "${monument.aqiValue} AQI",
                    label = "Air quality",
                    icon = Icons.Rounded.Air,
                    accentColor = HgAlertText,
                    iconBg = HgAlertBg,
                    modifier = Modifier.weight(1f),
                    onClick = onOpenPollution
                )
            }
            HeritageCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Seasonal humidity trend", style = MaterialTheme.typography.titleSmall)
                        Text("Peak condensation risk: Jul–Sep", style = MaterialTheme.typography.bodySmall, color = HgSlate)
                    }
                    ConditionPill(ConditionStatus.WATCH)
                }
                Spacer(modifier = Modifier.height(12.dp))
                HeritageLineChart(points = humiditySeries, lineColor = HgGold, unit = "%")
            }
            Text("Detailed monitors", style = MaterialTheme.typography.titleMedium)
            MenuRowCard("Temperature monitoring", "Thermal expansion & diurnal cycling", Icons.Rounded.Thermostat, onClick = onOpenTemp)
            MenuRowCard("Humidity monitoring", "Relative humidity & salt crystallization", Icons.Rounded.WaterDrop, HgInfoBg, HgInfoText, onClick = onOpenHumidity)
            MenuRowCard("Rainfall monitoring", "Monsoon runoff & plinth splashback", Icons.Rounded.Grain, HgInfoBg, HgInfoText, onClick = onOpenRainfall)
            MenuRowCard("Pollution monitoring", "PM2.5, SO₂ & NO₂ surface deposition", Icons.Rounded.Air, HgAlertBg, HgAlertText, onClick = onOpenPollution)
            HgPrimaryButton(text = "Open predictive analytics", icon = Icons.Rounded.Assessment, onClick = onOpenPredictive)
            SampleDataBanner()
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun EnvironmentalDetailScreen(
    eyebrow: String,
    title: String,
    subtitle: String,
    currentValue: String,
    unitLabel: String,
    status: ConditionStatus,
    icon: ImageVector,
    accentColor: Color,
    trackColor: Color,
    series: List<DataPoint>,
    useBarChart: Boolean,
    chartUnit: String,
    metrics: List<Pair<String, String>>,
    advisory: String,
    onBack: () -> Unit,
    onOpenPredictive: () -> Unit
) {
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
                Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            HeritageCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        EyebrowLabel("Current reading (sample)")
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(currentValue, style = MaterialTheme.typography.displayLarge, color = accentColor)
                        Text(unitLabel, style = MaterialTheme.typography.bodySmall, color = HgSlate)
                    }
                    ConditionPill(status)
                }
            }
            HeritageCard {
                Text("6-month trend", style = MaterialTheme.typography.titleSmall)
                Spacer(modifier = Modifier.height(12.dp))
                if (useBarChart) {
                    HeritageBarChart(points = series, barColor = accentColor, trackColor = trackColor, unit = chartUnit)
                } else {
                    HeritageLineChart(points = series, lineColor = accentColor, unit = chartUnit)
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                metrics.forEach { (label, value) ->
                    HeritageCard(modifier = Modifier.weight(1f), contentPadding = PaddingValues(12.dp)) {
                        EyebrowLabel(label)
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(value, style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
            HeritageCard(containerColor = HgGoldSoft.copy(alpha = 0.5f), borderColor = HgGold.copy(alpha = 0.3f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    androidx.compose.material3.Icon(imageVector = icon, contentDescription = null, tint = HgBronze)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Conservation note", style = MaterialTheme.typography.titleSmall)
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(advisory, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            HgSecondaryButton(text = "View impact in predictive analytics", onClick = onOpenPredictive)
            SampleDataBanner()
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun FutureDamagePredictionScreen(
    monument: Monument,
    scenarios: List<ForecastScenario>,
    onBack: () -> Unit,
    onOpenFuture3D: () -> Unit,
    onOpenEnvironment: () -> Unit
) {
    var selectedIdx by remember { mutableIntStateOf(1) }
    val selected = scenarios[selectedIdx]
    val chartPoints = scenarios.map { DataPoint(it.year.toString(), it.projectedCrackMm) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Future damage prediction", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("PREDICTIVE CONSERVATION")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Future damage prediction", style = MaterialTheme.typography.displaySmall)
                Text(
                    "${monument.name} · ${monument.material}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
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
                            Text(
                                text = "${s.year}",
                                style = MaterialTheme.typography.labelLarge,
                                color = if (active) HgInk else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
            HeritageCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        EyebrowLabel("${selected.year} scenario (sample)")
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("${selected.projectedCrackMm} mm", style = MaterialTheme.typography.displaySmall, color = HgAlertText)
                        Text("Projected max crack width", style = MaterialTheme.typography.bodySmall, color = HgSlate)
                    }
                    ScoreRingGauge(
                        score = selected.riskScore,
                        label = "RISK",
                        ringColor = if (selected.riskScore >= 70) HgAlertDot else HgGold
                    )
                }
            }
            HeritageCard {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Crack growth projection", style = MaterialTheme.typography.titleSmall)
                    Surface(shape = RoundedCornerShape(999.dp), color = HgGoldSoft) {
                        Text(
                            "Illustrative forecast",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, letterSpacing = 0.2.sp),
                            color = HgBronze,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                HeritageLineChart(points = chartPoints, lineColor = HgGold, unit = "mm")
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                HeritageCard(modifier = Modifier.weight(1f), contentPadding = PaddingValues(12.dp)) {
                    EyebrowLabel("Est. erosion")
                    Text("${selected.projectedErosionPercent}%", style = MaterialTheme.typography.titleLarge)
                }
                HeritageCard(modifier = Modifier.weight(1f), contentPadding = PaddingValues(12.dp)) {
                    EyebrowLabel("Climate driver")
                    Text(selected.humidityImpact, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold))
                }
            }
            HeritageCard(containerColor = HgWarningBg.copy(alpha = 0.65f)) {
                Text("Recommended action", style = MaterialTheme.typography.titleSmall)
                Spacer(modifier = Modifier.height(4.dp))
                Text(selected.recommendation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            HgPrimaryButton(text = "Open future 3D visualisation", onClick = onOpenFuture3D)
            HgSecondaryButton(text = "View environmental outlook", icon = Icons.Rounded.WbSunny, onClick = onOpenEnvironment)
            SampleDataBanner()
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun PredictiveAnalyticsDashboardScreen(
    monuments: List<Monument>,
    scenarios: List<ForecastScenario>,
    onBack: () -> Unit,
    onOpenFuturePrediction: () -> Unit,
    onOpenFuture3D: () -> Unit,
    onOpenEnvironment: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        HeritageTopBar(title = "Predictive analytics", onBack = onBack)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                EyebrowLabel("CONSERVATION INTELLIGENCE")
                Spacer(modifier = Modifier.height(4.dp))
                Text("Predictive analytics", style = MaterialTheme.typography.displaySmall)
                Text(
                    "Combined risk index across all tracked heritage sites.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            HeritageCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        EyebrowLabel("Portfolio risk score")
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Moderate exposure", style = MaterialTheme.typography.titleLarge)
                        Text("Monsoon humidity is the primary projected driver for 2026–2030.", style = MaterialTheme.typography.bodySmall, color = HgSlate)
                    }
                    ScoreRingGauge(score = 64, label = "INDEX", ringColor = HgGold)
                }
            }
            HeritageCard {
                Text("Risk trajectory by year (sample)", style = MaterialTheme.typography.titleSmall)
                Spacer(modifier = Modifier.height(10.dp))
                HeritageBarChart(
                    points = scenarios.map { DataPoint(it.year.toString(), it.riskScore.toFloat()) },
                    barColor = HgGold,
                    trackColor = HgGoldSoft
                )
            }
            Text("Site risk ranking", style = MaterialTheme.typography.titleMedium)
            monuments.forEach { m ->
                MenuRowCard(
                    title = m.name,
                    subtitle = "Crack ${m.crackWidthMm} mm · Erosion ${m.erosionPercent}% · RH ${m.humidityPercent}%",
                    icon = Icons.Rounded.Assessment,
                    iconBg = if (m.condition == ConditionStatus.STABLE) HgStableBg else HgAlertBg,
                    iconTint = if (m.condition == ConditionStatus.STABLE) HgStableText else HgAlertText,
                    trailing = { ConditionPill(m.condition) },
                    onClick = onOpenFuturePrediction
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                HgPrimaryButton(text = "Damage forecast", onClick = onOpenFuturePrediction, modifier = Modifier.weight(1f))
                HgSecondaryButton(text = "Future 3D", onClick = onOpenFuture3D, modifier = Modifier.weight(1f))
            }
            HgSecondaryButton(text = "Open environment dashboard", onClick = onOpenEnvironment)
            SampleDataBanner()
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}
