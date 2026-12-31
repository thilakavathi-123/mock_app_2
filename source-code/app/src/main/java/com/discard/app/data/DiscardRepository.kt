package com.discard.app.data

import com.discard.app.model.DiscardCategory
import com.discard.app.model.DiscardDecision
import com.discard.app.model.DiscardItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

interface DiscardRepository {
    val items: StateFlow<List<DiscardItem>>
    fun addItem(title: String, note: String, category: DiscardCategory)
    fun updateDecision(itemId: String, decision: DiscardDecision)
    fun deleteItem(itemId: String)
    fun clearResolved()
}

class InMemoryDiscardRepository : DiscardRepository {

    private val _items = MutableStateFlow(
        listOf(
            DiscardItem(
                id = UUID.randomUUID().toString(),
                title = "Old USB charging cables",
                note = "Drawer beside the desk",
                category = DiscardCategory.ELECTRONICS,
                decision = DiscardDecision.PENDING
            ),
            DiscardItem(
                id = UUID.randomUUID().toString(),
                title = "Expired warranty receipts",
                note = "Filing folder 2022",
                category = DiscardCategory.DOCUMENTS,
                decision = DiscardDecision.PENDING
            ),
            DiscardItem(
                id = UUID.randomUUID().toString(),
                title = "Unused winter jacket",
                note = "Good condition, donate locally",
                category = DiscardCategory.CLOTHING,
                decision = DiscardDecision.DONATED
            )
        )
    )

    override val items: StateFlow<List<DiscardItem>> = _items.asStateFlow()

    override fun addItem(title: String, note: String, category: DiscardCategory) {
        val trimmed = title.trim()
        if (trimmed.isEmpty()) return
        val newItem = DiscardItem(
            id = UUID.randomUUID().toString(),
            title = trimmed,
            note = note.trim(),
            category = category,
            decision = DiscardDecision.PENDING
        )
        _items.update { current -> listOf(newItem) + current }
    }

    override fun updateDecision(itemId: String, decision: DiscardDecision) {
        _items.update { current ->
            current.map { item ->
                if (item.id == itemId) item.copy(decision = decision) else item
            }
        }
    }

    override fun deleteItem(itemId: String) {
        _items.update { current -> current.filterNot { it.id == itemId } }
    }

    override fun clearResolved() {
        _items.update { current ->
            current.filter { it.decision == DiscardDecision.PENDING }
        }
    }
}
