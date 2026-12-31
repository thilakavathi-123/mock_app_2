package com.discard.app.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.discard.app.ui.components.AppHeader
import com.discard.app.ui.components.DiscardDangerButton
import com.discard.app.ui.components.EmergencyWarningBanner
import com.discard.app.ui.components.SafetyInstructionCard

@Composable
fun SosAssistanceScreen() {
    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            AppHeader(
                title = "SOS Assistance",
                subtitle = "Calm, step-by-step actions during an urgent situation"
            )
        }
        item {
            EmergencyWarningBanner(
                title = "Dialer Only",
                message = "DISCARD does not track your live GPS or send automatic alerts. Tapping below opens your device's dialer so you decide when to call."
            )
        }
        item {
            DiscardDangerButton(
                text = "Open Dialer (112)",
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:112"))
                    context.startActivity(intent)
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
        item {
            SafetyInstructionCard(
                stepNumber = 1,
                title = "Move to safety",
                description = "If you are in immediate danger, step away from fire, floodwater, smoke, or unstable structures.",
                completed = false,
                onToggleCompleted = {}
            )
        }
        item {
            SafetyInstructionCard(
                stepNumber = 2,
                title = "State your location clearly",
                description = "When speaking to responders, share landmarks, street names, and the number of people needing help.",
                completed = false,
                onToggleCompleted = {}
            )
        }
        item {
            SafetyInstructionCard(
                stepNumber = 3,
                title = "Conserve phone battery",
                description = "Lower screen brightness and close unused apps while waiting for assistance.",
                completed = false,
                onToggleCompleted = {}
            )
        }
    }
}
