package com.discard.app.model

enum class FlashcardDifficulty(val label: String) {
    EASY("Easy"),
    MEDIUM("Medium"),
    HARD("Hard")
}

data class SafetyFlashcard(
    val id: String,
    val question: String,
    val answer: String,
    val safetyTip: String,
    val category: String,
    val difficulty: FlashcardDifficulty = FlashcardDifficulty.EASY
)
