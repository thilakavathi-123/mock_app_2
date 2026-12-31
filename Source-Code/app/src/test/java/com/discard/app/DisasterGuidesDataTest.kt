package com.discard.app

import com.discard.app.data.DisasterGuidesData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DisasterGuidesDataTest {

    @Test
    fun allCategories_containsEightDisasters() {
        assertEquals(8, DisasterGuidesData.all.size)
    }

    @Test
    fun allCategories_haveCompleteEducationalFields() {
        DisasterGuidesData.all.forEach { guide ->
            assertTrue(guide.name.isNotBlank())
            assertTrue(guide.definition.isNotBlank())
            assertTrue(guide.causes.isNotEmpty())
            assertTrue(guide.warningSigns.isNotEmpty())
            assertTrue(guide.possibleImpacts.isNotEmpty())
            assertTrue(guide.preventionMethods.isNotEmpty())
            assertTrue(guide.beforeInstructions.isNotEmpty())
            assertTrue(guide.duringInstructions.isNotEmpty())
            assertTrue(guide.afterInstructions.isNotEmpty())
            assertTrue(guide.source.isNotBlank())
        }
    }
}
