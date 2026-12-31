package com.discard.app

import com.discard.app.data.InMemoryDiscardRepository
import com.discard.app.model.DiscardCategory
import com.discard.app.model.DiscardDecision
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DiscardViewModelTest {

    @Test
    fun addItem_addsPendingItemToTop() {
        val repository = InMemoryDiscardRepository()
        val initialCount = repository.items.value.size

        repository.addItem("Old headphones", "Top shelf", DiscardCategory.ELECTRONICS)

        val items = repository.items.value
        assertEquals(initialCount + 1, items.size)
        assertEquals("Old headphones", items.first().title)
        assertEquals(DiscardDecision.PENDING, items.first().decision)
    }

    @Test
    fun updateDecision_changesItemState() {
        val repository = InMemoryDiscardRepository()
        val firstPending = repository.items.value.first { it.decision == DiscardDecision.PENDING }

        repository.updateDecision(firstPending.id, DiscardDecision.RECYCLED)

        val updated = repository.items.value.first { it.id == firstPending.id }
        assertEquals(DiscardDecision.RECYCLED, updated.decision)
    }

    @Test
    fun clearResolved_removesOnlyNonPendingItems() {
        val repository = InMemoryDiscardRepository()

        repository.clearResolved()

        assertTrue(repository.items.value.all { it.decision == DiscardDecision.PENDING })
    }
}
