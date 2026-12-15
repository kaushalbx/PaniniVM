package dev.panini.derivation

import dev.panini.core.*
import kotlin.test.*

/** 6.1.131 दिव उत्, not 6.1.66 लोपो व्योर्वलि, for the pada दिव्: Kāśikā द्युभ्याम्, द्युभिः; दिवौ is no pada. */
class DivaUtTest {
    private val engine = SubantaEngine()

    @Test fun `pada div takes u and then yan`() {
        for ((form, expected) in listOf((Vibhakti.TRTIYA to Vacana.DVIVACANA) to "द्युभ्याम्",
                (Vibhakti.TRTIYA to Vacana.BAHUVACANA) to "द्युभिः", (Vibhakti.SAPTAMI to Vacana.BAHUVACANA) to "द्युषु")) {
            val result = engine.derive(SubantaDerivationRequest("दिव्", form.first, form.second, linga = Linga.STRI))
            assertEquals(expected, result.final.surface)
            val trace = result.applications.map { it.sutra }
            assertTrue("6.1.131" in trace && "6.1.66" !in trace, trace.toString())
        }
    }

    @Test fun `div before a vowel is no pada and keeps v`() {
        val result = engine.derive(SubantaDerivationRequest("दिव्", Vibhakti.PRATHAMA, Vacana.DVIVACANA, linga = Linga.STRI))
        assertEquals("दिवौ", result.final.surface)
        assertTrue(result.applications.none { it.sutra == "6.1.131" })
    }
}
