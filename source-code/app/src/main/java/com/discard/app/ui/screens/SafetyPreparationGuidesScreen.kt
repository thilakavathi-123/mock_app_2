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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.discard.app.data.PreparationGuidesData
import com.discard.app.model.PreparationGuide
import com.discard.app.ui.components.AppHeader
import com.discard.app.ui.theme.EmergencyRed
import com.discard.app.ui.theme.SafetyGreen
import com.discard.app.ui.theme.SafetyOrange

@Composable
fun SafetyPreparationGuidesScreen() {
    var expandedId by remember { mutableStateOf<String?>(null) }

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
                subtitle = "10 offline-ready guides for households and students"
            )
        }
        items(PreparationGuidesData.all, key = { it.id }) { guide ->
            GuideCard(
                guide = guide,
                expanded = expandedId == guide.id,
                onToggle = {
                    expandedId = if (expandedId == guide.id) null else guide.id
                }
            )
        }
    }
}

@Composable
private fun GuideCard(
    guide: PreparationGuide,
    expanded: Boolean,
    onToggle: () -> Unit
) {
    Card(
        onClick = onToggle,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = guide.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = guide.explanation,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "Relevant: ${guide.relevantDisasters.joinToString(", ")}",
                style = MaterialTheme.typography.labelMedium,
                color = SafetyOrange
            )

            if (expanded) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Required Materials",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                guide.requiredMaterials.forEach {
                    Text(text = "• $it", style = MaterialTheme.typography.bodyMedium)
                }

                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Step-by-Step Instructions",
                    style = MaterialTheme.typography.labelLarge,
                    color = SafetyGreen
                )
                guide.steps.forEachIndexed { index, step ->
                    Text(text = "${index + 1}. $step", style = MaterialTheme.typography.bodyMedium)
                }

                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Important Warnings",
                    style = MaterialTheme.typography.labelLarge,
                    color = EmergencyRed
                )
                guide.warnings.forEach {
                    Text(text = "• $it", style = MaterialTheme.typography.bodyMedium)
                }
            } else {
                Text(
                    text = "Tap to view materials, steps, and warnings",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
