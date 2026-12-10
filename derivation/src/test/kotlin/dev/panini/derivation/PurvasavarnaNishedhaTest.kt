package dev.panini.derivation

import dev.panini.core.*
import kotlin.test.*

/** 6.1.104 नादिचि and 6.1.105 दीर्घाज्जसि च forbid 6.1.102; the Kāśikā's examples, each with its sūtra in the trace. */
class PurvasavarnaNishedhaTest {
    private val engine = SubantaEngine()

    @Test fun `pūrvasavarṇa is forbidden after a before ic and after a long vowel before jas or ic`() {
        val cases = listOf(
            Triple("वृक्ष", Linga.PUMS, Vacana.DVIVACANA) to ("वृक्षौ" to "6.1.104"),
            Triple("कुमारी", Linga.STRI, Vacana.DVIVACANA) to ("कुमार्यौ" to "6.1.105"),
            Triple("कुमारी", Linga.STRI, Vacana.BAHUVACANA) to ("कुमार्यः" to "6.1.105"),
            Triple("ब्रह्मबन्धू", Linga.STRI, Vacana.BAHUVACANA) to ("ब्रह्मबन्ध्वः" to "6.1.105"),
        )
        for ((request, expected) in cases) {
            val (stem, linga, vacana) = request
            val result = engine.derive(SubantaDerivationRequest(stem, Vibhakti.PRATHAMA, vacana, linga = linga))
            assertEquals(expected.first, result.final.surface)
            val trace = result.applications.map { it.sutra }
            assertTrue(expected.second in trace && "6.1.102" !in trace, "$stem: $trace")
        }
    }

    @Test fun `pūrvasavarṇa still applies where neither prohibition reaches`() {
        for ((request, expected) in listOf(
            Triple("हरि", Vibhakti.PRATHAMA, Vacana.DVIVACANA) to "हरी",
            Triple("वृक्ष", Vibhakti.PRATHAMA, Vacana.BAHUVACANA) to "वृक्षाः",
            Triple("वृक्ष", Vibhakti.DVITIYA, Vacana.BAHUVACANA) to "वृक्षान्")) {
            val (stem, vibhakti, vacana) = request
            val result = engine.derive(SubantaDerivationRequest(stem, vibhakti, vacana, linga = Linga.PUMS))
            assertEquals(expected, result.final.surface)
            assertTrue(result.applications.any { it.sutra == "6.1.102" })
        }
    }
}
