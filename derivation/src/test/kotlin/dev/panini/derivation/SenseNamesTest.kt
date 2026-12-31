package dev.panini.derivation

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.KrtAffixSutra
import dev.panini.ashtadhyayi.TaddhitaAffixSutra
import kotlin.test.Test
import kotlin.test.assertEquals

class SenseNamesTest {
    @Test fun `every sense a sutra gives an affix in has a name`() {
        val senses = Ashtadhyayi.executableSutras.flatMap { (it as? TaddhitaAffixSutra)?.senses ?: (it as? KrtAffixSutra)?.senses.orEmpty() }.toSet()
        assertEquals(emptyList(), senses.filter { SenseNames.of(it) == null })
    }

    @Test fun `a stated sense chooses the sutra`() {
        fun sutra(affix: String, sense: String) = StatedAffixes.taddhita("दधि", affix, stated = SenseNames.named(sense)).map { "${it.stem} ${it.sutra}" }
        assertEquals(listOf("दाधिक 4.4.3"), sutra("ठक्", "संस्कृत"))
        assertEquals(listOf("दाधिक 4.4.8"), sutra("ठक्", "चरति"))
        assertEquals(emptyList(), sutra("ठक्", "गोत्र"))
    }
}
