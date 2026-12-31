package com.discard.app.model

enum class DiscardCategory(val label: String) {
    CLOTHING("Clothing"),
    ELECTRONICS("Electronics"),
    DOCUMENTS("Documents"),
    HOME("Home"),
    DIGITAL("Digital"),
    OTHER("Other")
}

enum class DiscardDecision(val label: String) {
    PENDING("Pending"),
    DISCARDED("Discarded"),
    DONATED("Donated"),
    RECYCLED("Recycled"),
    KEPT("Kept")
}

data class DiscardItem(
    val id: String,
    val title: String,
    val note: String = "",
    val category: DiscardCategory = DiscardCategory.OTHER,
    val decision: DiscardDecision = DiscardDecision.PENDING,
    val createdAtMillis: Long = System.currentTimeMillis()
)
