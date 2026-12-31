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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.discard.app.model.DisasterGuide
import com.discard.app.ui.components.AppHeader
import com.discard.app.ui.theme.EmergencyRed
import com.discard.app.ui.theme.SafetyGreen
import com.discard.app.ui.theme.SafetyOrange

@Composable
fun DisasterDetailScreen(
    guide: DisasterGuide,
    onBack: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 8.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                    contentDescription = "Back",
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }
            AppHeader(
                title = guide.name,
                subtitle = "Source: ${guide.source}"
            )
        }

        item {
            SectionCard(title = "Definition", body = guide.definition)
        }
        item {
            BulletSectionCard(title = "Causes", items = guide.causes)
        }
        item {
            BulletSectionCard(
                title = "Warning Signs",
                items = guide.warningSigns,
                accentColor = SafetyOrange
            )
        }
        item {
            BulletSectionCard(
                title = "Possible Impacts",
                items = guide.possibleImpacts,
                accentColor = EmergencyRed
            )
        }
        item {
            BulletSectionCard(
                title = "Prevention Methods",
                items = guide.preventionMethods,
                accentColor = SafetyGreen
            )
        }
        item {
            BulletSectionCard(
                title = "Before the Disaster",
                items = guide.beforeInstructions,
                accentColor = SafetyOrange
            )
        }
        item {
            BulletSectionCard(
                title = "During the Disaster",
                items = guide.duringInstructions,
                accentColor = EmergencyRed
            )
        }
        item {
            BulletSectionCard(
                title = "After the Disaster",
                items = guide.afterInstructions,
                accentColor = SafetyGreen
            )
        }
    }
}

@Composable
private fun SectionCard(title: String, body: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = body,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun BulletSectionCard(
    title: String,
    items: List<String>,
    accentColor: Color = MaterialTheme.colorScheme.primary
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = accentColor
            )
            items.forEach { line ->
                Text(
                    text = "• $line",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}
