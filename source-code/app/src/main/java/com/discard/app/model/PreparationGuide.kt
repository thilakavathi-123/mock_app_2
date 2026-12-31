package com.discard.app.model

data class PreparationGuide(
    val id: String,
    val title: String,
    val explanation: String,
    val requiredMaterials: List<String>,
    val steps: List<String>,
    val warnings: List<String>,
    val relevantDisasters: List<String>
)
