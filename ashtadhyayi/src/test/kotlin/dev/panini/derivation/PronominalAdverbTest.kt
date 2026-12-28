package dev.panini.derivation

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.DerivationalMeaning.*
import kotlin.test.Test
import kotlin.test.assertEquals

/** The adverbs of 5.3.7–5.3.25 with the Kāśikā's own examples. */
class PronominalAdverbTest {
    private val engine = DerivationEngine(Ashtadhyayi.executableSutras)

    /** Every word the rules allow; the undeclined stem of a branch that takes no affix is left out. */
    private fun words(stem: String, meaning: DerivationalMeaning): Set<String> =
        engine.deriveAll(TaddhitaDerivationRequest(stem, meaning).initialState())
            .filter { result -> result.applications.any { it.action == dev.panini.sutra.SutraAction.PRATYAYA_SELECTION } }
            // Doubling and final nasalisation are options of sound every word has.
            .filter { result -> result.applications.none { it.sutra in setOf("8.4.46", "8.4.47", "8.4.57") } }
            .map { it.final.surface }.toSet()

    @Test
    fun `the adverbs of place time and manner are derived`() {
        val expected = listOf(
            Triple("एतद्", APADANA, setOf("अतः")), Triple("इदम्", APADANA, setOf("इतः")),
            Triple("परि", SARVOBHAYA, setOf("परितः")), Triple("अभि", SARVOBHAYA, setOf("अभितः")),
            Triple("एतद्", SAPTAMI_ARTHA, setOf("अत्र")), Triple("इदम्", SAPTAMI_ARTHA, setOf("इह")), Triple("किम्", SAPTAMI_ARTHA, setOf("क्व", "कुत्र")),
            Triple("यद्", SAPTAMI_ARTHA, setOf("यत्र")), Triple("सर्व", SAPTAMI_ARTHA, setOf("सर्वत्र")),
            Triple("सर्व", KALA, setOf("सर्वदा", "सदा")), Triple("एक", KALA, setOf("एकदा")), Triple("अन्य", KALA, setOf("अन्यदा")),
            Triple("किम्", KALA, setOf("कदा")), Triple("यद्", KALA, setOf("यदा")), Triple("तद्", KALA, setOf("तदा", "तदानीम्")),
            Triple("इदम्", KALA, setOf("एतर्हि", "अधुना", "इदानीम्")),
            Triple("किम्", ANADYATANA, setOf("कर्हि", "कदा")), Triple("यद्", ANADYATANA, setOf("यर्हि", "यदा")), Triple("तद्", ANADYATANA, setOf("तर्हि", "तदा")),
            Triple("एतद्", ANADYATANA, setOf("एतर्हि")),
            Triple("तद्", PRAKARA, setOf("तथा")), Triple("यद्", PRAKARA, setOf("यथा")), Triple("सर्व", PRAKARA, setOf("सर्वथा")),
            Triple("इदम्", PRAKARA, setOf("इत्थम्")), Triple("एतद्", PRAKARA, setOf("इत्थम्")), Triple("किम्", PRAKARA, setOf("कथम्")),
            Triple("समान", AHAN, setOf("सद्यः")), Triple("इदम्", AHAN, setOf("अद्य")), Triple("पर", AHAN, setOf("परेद्यवि")),
            Triple("पूर्व", AHAN, setOf("पूर्वेद्युः")), Triple("अन्य", AHAN, setOf("अन्येद्युः")), Triple("उभय", AHAN, setOf("उभयेद्युः")),
            Triple("पूर्व", SAMVATSARA, setOf("परुत्", "परुद्")), Triple("पूर्वतर", SAMVATSARA, setOf("परारि")), Triple("इदम्", SAMVATSARA, setOf("ऐषमः")),
        )
        val differing = expected.mapNotNull { (stem, meaning, forms) ->
            val got = runCatching { words(stem, meaning) }.getOrElse { setOf(it.message.orEmpty().take(300)) }
            if (got == forms) null else "$stem $meaning: $got, not $forms"
        }
        assertEquals("", differing.joinToString("\n"))
    }

    @Test
    fun `an ordinary noun or an excluded pronoun takes none of them`() {
        for (stem in listOf("वृक्ष", "द्वि", "युष्मद्")) for (meaning in listOf(KALA, ANADYATANA, PRAKARA, SAPTAMI_ARTHA))
            assertEquals(emptySet(), words(stem, meaning).filter { it.endsWith("दा") || it.endsWith("था") || it.endsWith("त्र") || it.endsWith("र्हि") }.toSet(), "$stem $meaning")
    }
}
