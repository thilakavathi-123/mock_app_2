package com.discard.app.model

enum class ReportSeverity(val label: String) {
    LOW("Low"),
    MODERATE("Moderate"),
    HIGH("High"),
    CRITICAL("Critical")
}

/**
 * Local disaster report stored strictly on the user's device.
 * Reports are NOT automatically transmitted to government authorities.
 */
data class DisasterReport(
    val id: String,
    val category: String,
    val description: String,
    val location: String,
    val dateTime: String,
    val severity: ReportSeverity = ReportSeverity.MODERATE,
    val imageAttachmentNote: String = ""
)
