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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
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
import com.discard.app.data.FlashcardsData
import com.discard.app.data.PreparationGuidesData
import com.discard.app.ui.components.AppHeader
import com.discard.app.ui.components.EmptyState
import com.discard.app.ui.theme.SafetyOrange

private data class SearchResultItem(
    val id: String,
    val type: String,
    val title: String,
    val subtitle: String,
    val disasterId: String? = null
)

@Composable
fun SearchContentScreen(
    onOpenDisaster: (String) -> Unit = {}
) {
    var query by remember { mutableStateOf("") }
    val trimmed = query.trim().lowercase()

    val emergencyInstructions = remember {
        listOf(
            "Check for immediate danger" to "Move away from fire, downed wires, or unstable structures.",
            "Contact local emergency services" to "Use your region's official emergency number when urgent help is needed."
        )
    }

    val results = if (trimmed.isEmpty()) {
        emptyList()
    } else {
        buildList {
            DisasterGuidesData.all
                .filter {
                    it.name.lowercase().contains(trimmed) ||
                        it.definition.lowercase().contains(trimmed)
                }
                .forEach {
                    add(SearchResultItem("cat_${it.id}", "Disaster Category", it.name, it.definition, it.id))
                }
            FlashcardsData.all
                .filter {
                    it.question.lowercase().contains(trimmed) ||
                        it.answer.lowercase().contains(trimmed) ||
                        it.category.lowercase().contains(trimmed)
                }
                .forEach {
                    add(SearchResultItem("fc_${it.id}", "Flashcard · ${it.category}", it.question, it.answer))
                }
            PreparationGuidesData.all
                .filter {
                    it.title.lowercase().contains(trimmed) ||
                        it.explanation.lowercase().contains(trimmed)
                }
                .forEach {
                    add(SearchResultItem("pg_${it.id}", "Preparation Guide", it.title, it.explanation))
                }
            emergencyInstructions
                .filter { (title, body) ->
                    title.lowercase().contains(trimmed) || body.lowercase().contains(trimmed)
                }
                .forEachIndexed { idx, (title, body) ->
                    add(SearchResultItem("ei_$idx", "Emergency Instruction", title, body))
                }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        AppHeader(
            title = "Search",
            subtitle = "Categories, flashcards, guides & emergency instructions"
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text("Search safety topics (e.g. flood, earthquake)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        when {
            trimmed.isEmpty() -> {
                EmptyState(
                    title = "Start typing to search",
                    message = "Find disaster categories, flashcards, preparation guides, and emergency instructions offline.",
                    icon = Icons.Outlined.Search
                )
            }
            results.isEmpty() -> {
                EmptyState(
                    title = "No matching results",
                    message = "Try another keyword such as \"flood\", \"fire\", \"kit\", or \"evacuation\".",
                    icon = Icons.Outlined.Search
                )
            }
            else -> {
                LazyColumn(
                    contentPadding = PaddingValues(bottom = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(results, key = { it.id }) { item ->
                        Card(
                            onClick = {
                                item.disasterId?.let(onOpenDisaster)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            )
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = item.type,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SafetyOrange
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = item.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = item.subtitle,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
