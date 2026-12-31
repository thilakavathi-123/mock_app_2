package com.discard.app

import com.discard.app.data.PreparationGuidesData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PreparationGuidesDataTest {

    @Test
    fun preparationGuides_containsTenGuides() {
        assertEquals(10, PreparationGuidesData.all.size)
    }

    @Test
    fun preparationGuides_allHaveStepsAndWarnings() {
        PreparationGuidesData.all.forEach { guide ->
            assertTrue(guide.title.isNotBlank())
            assertTrue(guide.explanation.isNotBlank())
            assertTrue(guide.requiredMaterials.isNotEmpty())
            assertTrue(guide.steps.isNotEmpty())
            assertTrue(guide.warnings.isNotEmpty())
        }
    }
}
