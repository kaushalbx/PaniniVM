package dev.panini.derivation

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.KrtAffixSutra
import dev.panini.core.KrtAffix
import dev.panini.unadipatha.PlainUnadiAffixes
import dev.panini.unadipatha.UnadiPatha
import kotlin.test.Test
import kotlin.test.assertEquals

class PlainUnadiAffixesTest {
    /** The list stands in a module below the sūtras, so it is compared with them here. */
    @Test fun `the affixes that need the marker are those the Ashtadhyayi gives to roots`() {
        val given = Ashtadhyayi.executableSutras.filterIsInstance<KrtAffixSutra>().flatMap { it.affixes }.map { it.replace("ँ", "") } + KrtAffix.entries.map { it.upadesha } + listOf("सन्", "यक्")
        val unadi = UnadiPatha.sutras.flatMap { sutra -> sutra.words.map { sutra.match(it).pratyaya } }.toSet()
        assertEquals(unadi.filter { it.replace("ँ", "") in given }.toSortedSet(), PlainUnadiAffixes.shared.toSortedSet())
    }

    /** वसँ + ष्ट्रन्: read as an Uṇādi word without the marker only because no sūtra of the Aṣṭādhyāyī gives the root alone that affix. */
    @Test fun `a shared affix is plain only where the Ashtadhyayi does not give it`() {
        val pairs = UnadiPatha.sutras.flatMap { sutra -> sutra.words.map { it.root.upadesha to sutra.match(it).pratyaya } }.distinct()
            .filter { (root, affix) -> affix in PlainUnadiAffixes.shared && !PlainUnadiAffixes.needsMarker(root, affix) }
        assertEquals(true, pairs.size > 80)
        val rules = Ashtadhyayi.executableSutras.filterIsInstance<KrtAffixSutra>()
        val engine = KrtSenseEngine()
        assertEquals(emptyList(), pairs.filter { (root, affix) -> rules.filter { affix in it.affixes }.flatMap { it.senses }.distinct().any { sense ->
            runCatching { engine.deriveAll(KrtSenseRequest(root, sense, affix = affix)) }.getOrDefault(emptyList()).any { it.spelling == null } } })
    }
}
