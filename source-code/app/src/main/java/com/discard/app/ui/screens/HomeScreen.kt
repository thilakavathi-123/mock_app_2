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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.Call
import androidx.compose.material.icons.outlined.Checklist
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.MedicalServices
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.discard.app.ui.components.DisasterCategoryCard
import com.discard.app.ui.components.DiscardPrimaryButton
import com.discard.app.ui.components.DiscardSecondaryButton
import com.discard.app.ui.components.FlashcardCard
import com.discard.app.ui.theme.EmergencyRed
import com.discard.app.ui.theme.SafetyGreen
import com.discard.app.ui.theme.SafetyOrange
import com.discard.app.ui.theme.Teal

@Composable
fun HomeScreen(
    onOpenLearn: () -> Unit,
    onOpenFlashcards: () -> Unit,
    onOpenGuides: () -> Unit,
    onOpenEmergencyInstructions: () -> Unit,
    onOpenChecklist: () -> Unit,
    onOpenSearch: () -> Unit,
    onOpenEmergencyContacts: () -> Unit = {},
    onOpenSos: () -> Unit = {},
    onOpenDisaster: (String) -> Unit = {}
) {
    var dailyCardRevealed by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 12.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Logo, App Name, and Search Shortcut
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.16f),
                    modifier = Modifier.size(44.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Shield,
                        contentDescription = "DISCARD logo",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(10.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "DISCARD",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Disaster Safety & Preparedness",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = onOpenSearch) {
                    Icon(
                        imageVector = Icons.Outlined.Search,
                        contentDescription = "Search safety topics",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }

        // Welcome Section
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Welcome back",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Build calm, practical readiness with short daily safety lessons and offline-friendly checklists.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Daily Disaster Safety Learning + Flashcard Shortcut
        item {
            Text(
                text = "Daily Disaster Safety Learning",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        item {
            FlashcardCard(
                tag = "Daily Flashcard · Earthquake",
                frontText = "What is the safest immediate action when shaking starts indoors?",
                backText = "Drop to your hands and knees, take Cover under sturdy furniture, and Hold On until the shaking stops.",
                isRevealed = dailyCardRevealed,
                onToggleReveal = { dailyCardRevealed = !dailyCardRevealed }
            )
        }

        item {
            DiscardSecondaryButton(
                text = "Open All Safety Flashcards",
                onClick = onOpenFlashcards,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Disaster Categories
        item {
            Text(
                text = "Disaster Categories",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                DisasterCategoryCard(
                    title = "Flood",
                    subtitle = "Drainage, evacuation, and waterborne safety",
                    icon = Icons.Outlined.WaterDrop,
                    accentColor = SafetyOrange,
                    onClick = { onOpenDisaster("flood") }
                )
                DisasterCategoryCard(
                    title = "Earthquake",
                    subtitle = "Drop, Cover, and Hold On preparedness",
                    icon = Icons.Outlined.Bolt,
                    accentColor = EmergencyRed,
                    onClick = { onOpenDisaster("earthquake") }
                )
                DisasterCategoryCard(
                    title = "Wildfire",
                    subtitle = "Evacuation planning and smoke safety",
                    icon = Icons.Outlined.LocalFireDepartment,
                    accentColor = EmergencyRed,
                    onClick = { onOpenDisaster("wildfire") }
                )
                DiscardSecondaryButton(
                    text = "View All 8 Disaster Categories",
                    onClick = onOpenLearn,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        // Emergency Preparedness & Safety Checklist Shortcut
        item {
            Text(
                text = "Emergency Preparedness",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                DiscardPrimaryButton(
                    text = "Preparation Guides",
                    onClick = onOpenGuides,
                    modifier = Modifier.weight(1f)
                )
                DiscardSecondaryButton(
                    text = "Checklist",
                    onClick = onOpenChecklist,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Emergency Guidance Section (Static Educational Guidance, No Fake Alerts)
        item {
            Text(
                text = "Emergency Guidance",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        item {
            DisasterCategoryCard(
                title = "Step-by-Step Emergency Instructions",
                subtitle = "General reference guidance for critical situations",
                icon = Icons.Outlined.MedicalServices,
                accentColor = EmergencyRed,
                onClick = onOpenEmergencyInstructions
            )
        }

        item {
            DisasterCategoryCard(
                title = "Safety Checklist",
                subtitle = "Review and complete your household readiness tasks",
                icon = Icons.Outlined.Checklist,
                accentColor = SafetyGreen,
                onClick = onOpenChecklist
            )
        }

        item {
            DisasterCategoryCard(
                title = "Emergency Contacts",
                subtitle = "Quick-dial national and local helpline numbers",
                icon = Icons.Outlined.Call,
                accentColor = Teal,
                onClick = onOpenEmergencyContacts
            )
        }

        item {
            DisasterCategoryCard(
                title = "SOS Assistance",
                subtitle = "Immediate offline crisis steps and direct dialer shortcut",
                icon = Icons.Outlined.Warning,
                accentColor = EmergencyRed,
                onClick = onOpenSos
            )
        }
    }
}
