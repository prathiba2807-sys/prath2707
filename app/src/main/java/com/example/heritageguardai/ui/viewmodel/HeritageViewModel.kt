package com.example.heritageguardai.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.heritageguardai.model.Monument
import com.example.heritageguardai.model.SampleData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class HeritageUiState(
    val monuments: List<Monument> = SampleData.monuments,
    val selectedMonument: Monument? = SampleData.monuments.firstOrNull(),
    val searchQuery: String = "",
    val activeFilter: String = "All",
    val maintenanceTasks: List<String> = listOf(
        "Micro-crack resin injection - Temple East Wing",
        "Moisture sensor recalibration - Sanctum Sanctorum",
        "Laser surface cleaning - Elephant Relief"
    ),
    val pdfExportStatus: String? = null,
    val sampleDataNotice: String = "Sample data · AI forecast model v4.2"
)

class HeritageViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(HeritageUiState())
    val uiState: StateFlow<HeritageUiState> = _uiState.asStateFlow()

    fun selectMonument(monument: Monument) {
        _uiState.update { it.copy(selectedMonument = monument) }
    }

    fun setSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun setActiveFilter(filter: String) {
        _uiState.update { it.copy(activeFilter = filter) }
    }

    fun addMaintenanceTask(task: String) {
        _uiState.update { it.copy(maintenanceTasks = it.maintenanceTasks + task) }
    }

    fun exportPdfReport(monumentName: String) {
        _uiState.update { it.copy(pdfExportStatus = "PDF Report successfully generated for $monumentName (Sample data)") }
    }

    fun clearPdfStatus() {
        _uiState.update { it.copy(pdfExportStatus = null) }
    }
}
