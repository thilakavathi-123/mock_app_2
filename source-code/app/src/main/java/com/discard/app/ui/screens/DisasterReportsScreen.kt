package com.discard.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.discard.app.data.LocalDisasterReportRepository
import com.discard.app.model.DisasterReport
import com.discard.app.model.ReportSeverity
import com.discard.app.ui.components.AppHeader
import com.discard.app.ui.components.DiscardDangerButton
import com.discard.app.ui.components.DiscardPrimaryButton
import com.discard.app.ui.components.DiscardSecondaryButton
import com.discard.app.ui.components.EmergencyWarningBanner
import com.discard.app.ui.components.EmptyState
import com.discard.app.ui.theme.EmergencyRed
import com.discard.app.ui.theme.SafetyOrange

@Composable
fun DisasterReportsScreen() {
    val repository = remember { LocalDisasterReportRepository() }
    val reports by repository.reports.collectAsState()

    val categories = listOf(
        "Flood", "Earthquake", "Cyclone", "Tsunami",
        "Landslide", "Wildfire", "Drought", "Industrial & Chemical"
    )

    var editingId by remember { mutableStateOf<String?>(null) }
    var category by remember { mutableStateOf(categories.first()) }
    var description by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var dateTime by remember { mutableStateOf("") }
    var severity by remember { mutableStateOf(ReportSeverity.MODERATE) }
    var imageNote by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    fun resetForm() {
        editingId = null
        category = categories.first()
        description = ""
        location = ""
        dateTime = ""
        severity = ReportSeverity.MODERATE
        imageNote = ""
        errorMessage = null
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            AppHeader(
                title = "Local Disaster Reports",
                subtitle = "Saved on this device only"
            )
        }

        item {
            EmergencyWarningBanner(
                title = "Local Storage Notice",
                message = "Reports are stored locally on your device only and are NOT automatically transmitted to government authorities. Location and images are only saved if you enter or attach them."
            )
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = if (editingId == null) "New Report" else "Edit Report",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Text("Category", style = MaterialTheme.typography.labelLarge)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(categories) { item ->
                            FilterChip(
                                selected = category == item,
                                onClick = { category = item },
                                label = { Text(item) }
                            )
                        }
                    }

                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it; errorMessage = null },
                        label = { Text("Description *") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = location,
                        onValueChange = { location = it; errorMessage = null },
                        label = { Text("Location (user-entered) *") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = dateTime,
                        onValueChange = { dateTime = it; errorMessage = null },
                        label = { Text("Date & time (e.g. 2026-12-31 14:30) *") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text("Severity", style = MaterialTheme.typography.labelLarge)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(ReportSeverity.entries) { level ->
                            FilterChip(
                                selected = severity == level,
                                onClick = { severity = level },
                                label = { Text(level.label) }
                            )
                        }
                    }

                    OutlinedTextField(
                        value = imageNote,
                        onValueChange = { imageNote = it },
                        label = { Text("Optional image attachment note / URI") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    if (errorMessage != null) {
                        Text(
                            text = errorMessage!!,
                            style = MaterialTheme.typography.bodyMedium,
                            color = EmergencyRed
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (editingId != null) {
                            DiscardSecondaryButton(
                                text = "Cancel",
                                onClick = { resetForm() },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        DiscardPrimaryButton(
                            text = if (editingId == null) "Save Locally" else "Update Report",
                            onClick = {
                                when {
                                    description.isBlank() ->
                                        errorMessage = "Please enter a brief description."
                                    location.isBlank() ->
                                        errorMessage = "Please enter a location."
                                    dateTime.isBlank() ->
                                        errorMessage = "Please enter the date and time."
                                    else -> {
                                        val report = DisasterReport(
                                            id = editingId ?: "",
                                            category = category,
                                            description = description.trim(),
                                            location = location.trim(),
                                            dateTime = dateTime.trim(),
                                            severity = severity,
                                            imageAttachmentNote = imageNote.trim()
                                        )
                                        if (editingId == null) {
                                            repository.saveReport(report)
                                        } else {
                                            repository.updateReport(report)
                                        }
                                        resetForm()
                                    }
                                }
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Saved Reports (${reports.size})",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        if (reports.isEmpty()) {
            item {
                EmptyState(
                    title = "No saved reports",
                    message = "Submitted reports will appear here and stay stored on your device."
                )
            }
        } else {
            items(reports, key = { it.id }) { report ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "${report.category} · ${report.severity.label}",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (report.severity == ReportSeverity.CRITICAL) EmergencyRed else SafetyOrange
                        )
                        Text(text = report.description, style = MaterialTheme.typography.bodyLarge)
                        Text(
                            text = "Location: ${report.location} · ${report.dateTime}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (report.imageAttachmentNote.isNotBlank()) {
                            Text(
                                text = "Attachment: ${report.imageAttachmentNote}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            DiscardSecondaryButton(
                                text = "Edit",
                                onClick = {
                                    editingId = report.id
                                    category = report.category
                                    description = report.description
                                    location = report.location
                                    dateTime = report.dateTime
                                    severity = report.severity
                                    imageNote = report.imageAttachmentNote
                                    errorMessage = null
                                }
                            )
                            DiscardDangerButton(
                                text = "Delete",
                                onClick = { repository.deleteReport(report.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}
