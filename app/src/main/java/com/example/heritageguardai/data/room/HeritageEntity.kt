package com.example.heritageguardai.data.room

import androidx.compose.runtime.Immutable
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "monuments")
data class MonumentEntity(
    @PrimaryKey val id: String,
    val name: String,
    val location: String,
    val era: String,
    val conditionStatus: String,
    val riskScore: Int,
    val imageUrl: String,
    val sampleDataLabel: String = "Sample data"
)

@Entity(tableName = "maintenance_tasks")
data class MaintenanceTaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val monumentId: String,
    val title: String,
    val priority: String,
    val dueDate: String,
    val status: String,
    val sampleDataLabel: String = "Sample data"
)
