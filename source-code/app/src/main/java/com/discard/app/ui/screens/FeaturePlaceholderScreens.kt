package com.discard.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Air
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.Landscape
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.Science
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material.icons.outlined.Waves
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.discard.app.data.DisasterGuidesData
import com.discard.app.ui.components.AppHeader
import com.discard.app.ui.components.DisasterCategoryCard
import com.discard.app.ui.components.EmptyState
import com.discard.app.ui.components.FlashcardCard
import com.discard.app.ui.components.SafetyInstructionCard
import com.discard.app.ui.theme.EmergencyRed
import com.discard.app.ui.theme.SafetyOrange

@Composable
fun LearnDisastersScreen(
    onOpenDisaster: (String) -> Unit = {}
) {
    val guides = DisasterGuidesData.all

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            AppHeader(
                title = "Learn Disasters",
                subtitle = "8 core disaster categories (NDMA, NDRF, WHO, Red Cross)"
            )
        }
        items(guides, key = { it.id }) { guide ->
            val (icon, accent) = when (guide.id) {
                "flood" -> Icons.Outlined.WaterDrop to SafetyOrange
                "earthquake" -> Icons.Outlined.Bolt to EmergencyRed
                "cyclone" -> Icons.Outlined.Air to SafetyOrange
                "tsunami" -> Icons.Outlined.Waves to EmergencyRed
                "landslide" -> Icons.Outlined.Landscape to SafetyOrange
                "wildfire" -> Icons.Outlined.LocalFireDepartment to EmergencyRed
                "drought" -> Icons.Outlined.WbSunny to SafetyOrange
                else -> Icons.Outlined.Science to EmergencyRed
            }
            DisasterCategoryCard(
                title = guide.name,
                subtitle = "Source: ${guide.source}",
                icon = icon,
                accentColor = accent,
                onClick = { onOpenDisaster(guide.id) }
            )
        }
    }
}

@Composable
fun FlashcardsScreen() {
    var card1 by remember { mutableStateOf(false) }
    var card2 by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            AppHeader(
                title = "Safety Flashcards",
                subtitle = "Tap any card to reveal the recommended action"
            )
        }
        item {
            FlashcardCard(
                tag = "Earthquake",
                frontText = "Should you run outside during active shaking?",
                backText = "No. Drop, Cover, and Hold On where you are until shaking stops.",
                isRevealed = card1,
                onToggleReveal = { card1 = !card1 }
            )
        }
        item {
            FlashcardCard(
                tag = "Flood",
                frontText = "What does 'Turn Around, Don't Drown' mean?",
                backText = "Avoid walking or driving through floodwater—even shallow moving water can be dangerous.",
                isRevealed = card2,
                onToggleReveal = { card2 = !card2 }
            )
        }
    }
}

@Composable
fun PreparationGuidesScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            AppHeader(
                title = "Preparation Guides",
                subtitle = "Practical steps before an emergency happens"
            )
        }
        item {
            SafetyInstructionCard(
                stepNumber = 1,
                title = "Pack an essentials kit",
                description = "Store water, flashlight, batteries, first aid supplies, and copies of key documents.",
                completed = false,
                onToggleCompleted = {}
            )
        }
        item {
            SafetyInstructionCard(
                stepNumber = 2,
                title = "Set a family meeting point",
                description = "Pick one safe place near home and another outside your neighborhood.",
                completed = false,
                onToggleCompleted = {}
            )
        }
    }
}

@Composable
fun EmergencyInstructionsScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            AppHeader(
                title = "Emergency Instructions",
                subtitle = "General educational guidance — always follow local authorities"
            )
        }
        item {
            SafetyInstructionCard(
                stepNumber = 1,
                title = "Check for immediate danger",
                description = "Move yourself and others away from fire, downed wires, or unstable structures.",
                completed = false,
                onToggleCompleted = {}
            )
        }
        item {
            SafetyInstructionCard(
                stepNumber = 2,
                title = "Contact local emergency services",
                description = "Use your region's official emergency number when urgent help is needed.",
                completed = false,
                onToggleCompleted = {}
            )
        }
    }
}

@Composable
fun SearchScreen() {
    var query by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        AppHeader(
            title = "Search",
            subtitle = "Find disaster topics, guides, and flashcards"
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text("Search safety topics") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(24.dp))
        EmptyState(
            title = if (query.isBlank()) "Start typing to search" else "Search coming soon",
            message = if (query.isBlank()) {
                "Look up earthquakes, floods, wildfires, or preparedness checklists."
            } else {
                "Full offline search indexing for \"$query\" will be connected in the next milestone."
            },
            icon = Icons.Outlined.Search
        )
    }
}
