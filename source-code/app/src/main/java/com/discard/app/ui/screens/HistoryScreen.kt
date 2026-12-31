package com.discard.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.discard.app.ui.components.AppHeader
import com.discard.app.ui.components.DiscardDangerButton
import com.discard.app.ui.components.EmptyState
import com.discard.app.ui.components.SafetyInstructionCard
import com.discard.app.viewmodel.DiscardViewModel

@Composable
fun HistoryScreen(viewModel: DiscardViewModel) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        AppHeader(
            title = "Completed",
            subtitle = "${state.totalDiscardedCount} safety tasks completed",
            trailingContent = {
                if (state.resolvedItems.isNotEmpty()) {
                    DiscardDangerButton(
                        text = "Clear",
                        onClick = { viewModel.clearResolved() }
                    )
                }
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (state.resolvedItems.isEmpty()) {
            EmptyState(
                title = "No completed tasks yet",
                message = "Complete a safety checklist item on the home screen to see it here."
            )
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                itemsIndexed(state.resolvedItems, key = { _, item -> item.id }) { index, item ->
                    SafetyInstructionCard(
                        stepNumber = index + 1,
                        title = item.title,
                        description = "${item.category.label} · ${item.decision.label}",
                        completed = true,
                        onToggleCompleted = {}
                    )
                }
            }
        }
    }
}
