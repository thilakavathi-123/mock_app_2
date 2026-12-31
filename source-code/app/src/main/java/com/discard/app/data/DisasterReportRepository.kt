package com.discard.app.data

import com.discard.app.model.DisasterReport
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

/**
 * Repository contract for local disaster reports (designed for Room DAO backing).
 */
interface DisasterReportRepository {
    val reports: StateFlow<List<DisasterReport>>
    fun saveReport(report: DisasterReport)
    fun updateReport(report: DisasterReport)
    fun deleteReport(id: String)
}

class LocalDisasterReportRepository : DisasterReportRepository {

    private val _reports = MutableStateFlow<List<DisasterReport>>(emptyList())
    override val reports: StateFlow<List<DisasterReport>> = _reports.asStateFlow()

    override fun saveReport(report: DisasterReport) {
        val withId = if (report.id.isBlank()) {
            report.copy(id = UUID.randomUUID().toString())
        } else {
            report
        }
        _reports.update { current -> listOf(withId) + current }
    }

    override fun updateReport(report: DisasterReport) {
        _reports.update { current ->
            current.map { if (it.id == report.id) report else it }
        }
    }

    override fun deleteReport(id: String) {
        _reports.update { current -> current.filterNot { it.id == id } }
    }
}
