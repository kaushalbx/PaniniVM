package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class DerivationCertificateTest {
    private val source = "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।"

    @Test fun `each word carries its derived form and the sutras behind it`() {
        val words = PvmUktiSadhaka().certify(source)
        assertEquals(listOf("द्वि+औट्", "त्रि+शस्", "च", "युज्+णिच्+लोट्+सिप्"), words.map { it.source })
        // The forms are the ones the readable rendering uses.
        val rendered = PvmUktiSadhaka().sadhayaScript(source)
        words.forEach { assertTrue(it.surface in rendered, "${it.surface} not in $rendered") }
        // Every inflected word is backed by a derivation whose final form is the word and whose sūtras are listed.
        words.filter { it.source != "च" }.forEach { word ->
            assertTrue(word.derivations.any { it.final.surface == word.surface && it.applications.isNotEmpty() },
                "${word.source}: ${word.derivations.map { it.final.surface }}")
        }
        val sutras = words.single { it.source == "त्रि+शस्" }.derivations.flatMap { it.applications }.map { it.sutra }
        assertTrue(sutras.isNotEmpty())
    }

    @Test fun `a word with an optional form names it`() {
        // 7.2.38 वॄतो वा: the इट् after वृ is optionally long, so वरीता and वरिता both stand; the sentence keeps the first.
        val word = PvmUktiSadhaka().certify("वृञ् + लुट् + तिप् ।").single()
        assertEquals("वरीता", word.surface)
        assertEquals(listOf("वरिता"), word.alternatives)
        assertEquals(emptyList(), PvmUktiSadhaka().certify("डुकृञ् + लुट् + तिप् ।").single().alternatives)
    }

    @Test
    fun `a word names the other forms its options allow`() {
        fun alternatives(source: String) = PvmUktiSadhaka().certify(source).single().let { it.surface to it.alternatives }
        assertEquals("तुदन्ती" to listOf("तुदती"), alternatives("तुद् + शतृ + ङीप् + सुँ ।"))
        assertEquals("करिष्यन्ती" to listOf("करिष्यती"), alternatives("डुकृञ् + लृट् + शतृ + ङीप् + सुँ ।"))
        assertEquals("भवन्ती" to emptyList(), alternatives("भू + शतृ + ङीप् + सुँ ।"))
        assertEquals("भवन्" to emptyList(), alternatives("भू + शतृ + सुँ ।"))
        assertEquals("करिष्यन्" to emptyList(), alternatives("डुकृञ् + लृट् + शतृ + सुँ ।"))
        assertEquals("करिष्यमाणः" to emptyList(), alternatives("डुकृञ् + लृट् + शानच् + सुँ ।"))
    }
}
