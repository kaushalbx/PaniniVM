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
    }

    @Test fun `a noun is offered what makes a verb of it`() {
        fun offered(before: String) = AffixSuggestions.after(before).associate { it.affix to "${it.word} ${it.sutra}" }
        val putra = offered("पुत्र + ")
        assertEquals("पुत्रीयति 3.1.8", putra["क्यच्"])
        assertEquals("पुत्रकाम्यति 3.1.9", putra["काम्यच्"])
        assertEquals("पुत्रायते 3.1.11", putra["क्यङ्"])
        assertEquals("पुत्रति vartika:3.1.11:acare-kvip", putra["क्विप्"])
        assertEquals(null, putra["णिच्"])
        assertEquals(null, putra["क्यष्"])
        assertEquals("मुण्डयति 3.1.21", offered("मुण्ड + ")["णिच्"])
        assertEquals("पुच्छयते 3.1.20", offered("पुच्छ + ")["णिङ्"])
        assertEquals("शब्दायते 3.1.17", offered("शब्द + ")["क्यङ्"])
        assertEquals("नमस्यति 3.1.19", offered("नमस् + ")["क्यच्"])
        assertEquals("लोहितायति 3.1.13", offered("लोहित + ")["क्यष्"])
    }

    /** 3.2.188 and 3.3.100 name the root, 3.2.1 asks for an object before it, and 3.2.154 names स्था. */
    @Test fun `a root is offered what a sutra gives it by name`() {
        fun offered(before: String) = AffixSuggestions.after(before).associate { it.affix.replace("ँ", "") to "${it.word} ${it.sutra}" }
        assertEquals("क्रिया 3.3.100", offered("डुकृञ् + ")["श"])
        assertEquals("कुम्भकार 3.2.1", offered("कुम्भ-डुकृञ् + ")["अण्"])
        assertEquals("उपस्थायुक 3.2.154", offered("उप + ष्ठा + ")["उकञ्"])
        assertEquals(null, offered("डुकृञ् + ")["यञ्"])
    }
}
