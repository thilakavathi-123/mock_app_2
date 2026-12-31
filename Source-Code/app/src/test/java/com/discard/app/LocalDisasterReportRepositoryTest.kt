package com.discard.app

import com.discard.app.data.LocalDisasterReportRepository
import com.discard.app.model.DisasterReport
import com.discard.app.model.ReportSeverity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LocalDisasterReportRepositoryTest {

    @Test
    fun saveEditAndDeleteReport_worksLocally() {
        val repo = LocalDisasterReportRepository()
        val report = DisasterReport(
            id = "r1",
            category = "Flood",
            description = "Water pooling on main road",
            location = "Sector 4",
            dateTime = "2026-12-31 10:00",
            severity = ReportSeverity.HIGH
        )

        repo.saveReport(report)
        assertEquals(1, repo.reports.value.size)

        repo.updateReport(report.copy(description = "Water receding"))
        assertEquals("Water receding", repo.reports.value.first().description)

        repo.deleteReport("r1")
        assertTrue(repo.reports.value.isEmpty())
    }
}
