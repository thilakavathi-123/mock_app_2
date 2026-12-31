package com.discard.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.discard.app.data.FlashcardsData
import com.discard.app.ui.components.AppHeader
import com.discard.app.ui.components.DiscardPrimaryButton
import com.discard.app.ui.components.DiscardSecondaryButton
import com.discard.app.ui.components.EmptyState
import com.discard.app.ui.components.FlashcardCard
import com.discard.app.ui.theme.SafetyGreen
import com.discard.app.ui.theme.SafetyOrange
import kotlin.random.Random

@Composable
fun InteractiveFlashcardsScreen() {
    var selectedCategory by remember { mutableStateOf("All") }
    var reviewLearnedOnly by remember { mutableStateOf(false) }
    var learnedIds by remember { mutableStateOf(setOf<String>()) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var isFlipped by remember { mutableStateOf(false) }

    val filteredCards = FlashcardsData.all.filter { card ->
        val matchesCategory = selectedCategory == "All" || card.category == selectedCategory
        val matchesLearned = !reviewLearnedOnly || learnedIds.contains(card.id)
        matchesCategory && matchesLearned
    }

    val safeIndex = if (filteredCards.isEmpty()) 0 else currentIndex.coerceIn(0, filteredCards.lastIndex)
    val currentCard = filteredCards.getOrNull(safeIndex)
    val progress = if (FlashcardsData.all.isEmpty()) 0f else {
        learnedIds.size.toFloat() / FlashcardsData.all.size.toFloat()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        AppHeader(
            title = "Safety Flashcards",
            subtitle = "${learnedIds.size} of ${FlashcardsData.all.size} learned · Offline ready"
        )

        Spacer(modifier = Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp),
            color = SafetyGreen,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )

        Spacer(modifier = Modifier.height(12.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            item {
                FilterChip(
                    selected = reviewLearnedOnly,
                    onClick = {
                        reviewLearnedOnly = !reviewLearnedOnly
                        currentIndex = 0
                        isFlipped = false
                    },
                    label = { Text("Learned (${learnedIds.size})") }
                )
            }
            items(FlashcardsData.categories) { category ->
                FilterChip(
                    selected = selectedCategory == category,
                    onClick = {
                        selectedCategory = category
                        currentIndex = 0
                        isFlipped = false
                    },
                    label = { Text(category) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (currentCard == null) {
            EmptyState(
                title = "No flashcards match this filter",
                message = if (reviewLearnedOnly) {
                    "Mark some flashcards as learned first to review them here."
                } else {
                    "Choose another disaster category."
                }
            )
        } else {
            val isLearned = learnedIds.contains(currentCard.id)
            Text(
                text = "Card ${safeIndex + 1} of ${filteredCards.size} · ${currentCard.difficulty.label}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))

            FlashcardCard(
                tag = currentCard.category,
                frontText = currentCard.question,
                backText = currentCard.answer,
                isRevealed = isFlipped,
                onToggleReveal = { isFlipped = !isFlipped }
            )

            if (isFlipped) {
                Spacer(modifier = Modifier.height(10.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "Safety Tip",
                            style = MaterialTheme.typography.labelLarge,
                            color = SafetyOrange
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = currentCard.safetyTip,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            DiscardPrimaryButton(
                text = if (isLearned) "Marked as Learned ✓" else "Mark as Learned",
                onClick = {
                    learnedIds = if (isLearned) {
                        learnedIds - currentCard.id
                    } else {
                        learnedIds + currentCard.id
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                DiscardSecondaryButton(
                    text = "Previous",
                    onClick = {
                        currentIndex = if (safeIndex > 0) safeIndex - 1 else filteredCards.lastIndex
                        isFlipped = false
                    },
                    modifier = Modifier.weight(1f)
                )
                DiscardSecondaryButton(
                    text = "Random",
                    onClick = {
                        if (filteredCards.size > 1) {
                            currentIndex = Random.nextInt(filteredCards.size)
                            isFlipped = false
                        }
                    },
                    modifier = Modifier.weight(1f)
                )
                DiscardSecondaryButton(
                    text = "Next",
                    onClick = {
                        currentIndex = if (safeIndex < filteredCards.lastIndex) safeIndex + 1 else 0
                        isFlipped = false
                    },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
