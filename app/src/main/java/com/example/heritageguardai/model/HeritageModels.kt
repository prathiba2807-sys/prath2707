package com.example.heritageguardai.model

import androidx.annotation.DrawableRes

enum class ConditionStatus(val label: String) {
    STABLE("Stable"),
    MODERATE("Moderate"),
    CRITICAL("Critical"),
    WATCH("Watch")
}

enum class PipelineStepStatus(val label: String) {
    COMPLETE("Complete"),
    IN_PROGRESS("In progress"),
    WAITING("Waiting")
}

data class Monument(
    val id: String,
    val name: String,
    val location: String,
    val state: String,
    val material: String,
    val period: String,
    val age: String,
    val condition: ConditionStatus,
    val description: String,
    val architecturalStyle: String,
    val dimensions: String,
    val conservationStatus: String,
    val coordinates: String,
    val lastInspection: String,
    val crackWidthMm: Float,
    val erosionPercent: Float,
    val humidityPercent: Int,
    val temperatureC: Float,
    val rainfallMm: Float,
    val aqiValue: Int,
    @DrawableRes val heroImageRes: Int,
    @DrawableRes val isolatedImageRes: Int
)

data class DamageFeature(
    val id: String,
    val name: String,
    val region: String,
    val metricValue: String,
    val severity: ConditionStatus,
    val confidencePercent: Int,
    val description: String,
    val markerX: Float, // 0f..1f relative to image width
    val markerY: Float  // 0f..1f relative to image height
)

data class InspectionEntry(
    val id: String,
    val title: String,
    val date: String,
    val summary: String,
    val crackWidthMm: Float,
    val observer: String,
    val status: ConditionStatus
)

data class PipelineStep(
    val title: String,
    val subtitle: String,
    val status: PipelineStepStatus
)

data class DataPoint(
    val label: String,
    val value: Float
)

data class ForecastScenario(
    val year: Int,
    val projectedCrackMm: Float,
    val projectedErosionPercent: Float,
    val riskScore: Int,
    val humidityImpact: String,
    val recommendation: String
)

data class RestorationProposal(
    val id: String,
    val region: String,
    val note: String,
    val referenceCount: Int,
    val isVerified: Boolean = false
)

data class MaintenanceTask(
    val id: String,
    val title: String,
    val monumentName: String,
    val dueDate: String,
    val priority: ConditionStatus,
    val category: String,
    val assignee: String,
    val completed: Boolean = false
)

data class ReportItem(
    val id: String,
    val title: String,
    val monumentName: String,
    val date: String,
    val format: String,
    val sizeMb: String,
    val category: String
)

data class NotificationItem(
    val id: String,
    val title: String,
    val detail: String,
    val timeAgo: String,
    val category: String,
    val isUnread: Boolean,
    val severity: ConditionStatus
)

data class FaqItem(
    val question: String,
    val answer: String
)
