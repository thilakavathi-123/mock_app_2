package com.discard.app

import com.discard.app.data.FlashcardsData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FlashcardsDataTest {

    @Test
    fun flashcards_coverAllEightCategories() {
        // "All" + 8 distinct disaster categories = 9 entries
        assertEquals(9, FlashcardsData.categories.size)
        assertEquals(16, FlashcardsData.all.size)
    }

    @Test
    fun flashcards_allHaveNonBlankContent() {
        FlashcardsData.all.forEach { card ->
            assertTrue(card.question.isNotBlank())
            assertTrue(card.answer.isNotBlank())
            assertTrue(card.safetyTip.isNotBlank())
            assertTrue(card.category.isNotBlank())
        }
    }
}
