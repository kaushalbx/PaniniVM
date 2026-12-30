package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals

class AffixSuggestionsTest {
    @Test fun `the stem before the caret`() {
        assertEquals("गर्ग", AffixSuggestions.stemBefore("राम + सुँ गर्ग + "))
        assertEquals("गर्ग", AffixSuggestions.stemBefore("गर्ग +"))
        assertEquals(null, AffixSuggestions.stemBefore("गर्ग + यञ् + "))
        assertEquals(null, AffixSuggestions.stemBefore("गर्ग "))
    }

    @Test fun `each affix comes with its word and sutra`() {
        val offered = AffixSuggestions.after("गर्ग + ").associate { it.affix to "${it.word} ${it.sutra}" }
        assertEquals("गार्ग्य 4.1.105", offered["यञ्"])
        assertEquals("गर्गत्व 5.1.119", offered["त्व"])
        assertEquals(null, offered["इतच्"])
        assertEquals(emptyList(), AffixSuggestions.after("डुकृञ् + "))
    }
}
