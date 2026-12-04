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
}
