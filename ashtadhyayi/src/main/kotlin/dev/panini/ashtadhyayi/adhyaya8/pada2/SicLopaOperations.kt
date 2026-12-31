package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.ashtadhyayi.adhyaya1.pada2.LingSicavAtmanepadesuSutra
import dev.panini.ashtadhyayi.adhyaya1.pada2.UshcaSutra
import dev.panini.ashtadhyayi.adhyaya7.pada2.ArdhadhatukasyedValadehSutra
import dev.panini.ashtadhyayi.adhyaya7.pada2.AtoHaladerLaghohSutra
import dev.panini.ashtadhyayi.adhyaya7.pada2.AtoLrantasyaSutra
import dev.panini.ashtadhyayi.adhyaya7.pada2.SiciVrddhihParasmaipadesuSutra
import dev.panini.ashtadhyayi.adhyaya7.pada2.VadavrajaHalantasyacahSutra
import dev.panini.ashtadhyayi.adhyaya7.pada2.YamaramanamatamSakCaSutra
import dev.panini.ashtadhyayi.adhyaya7.pada3.AstiSicoPrkteSutra
import dev.panini.ashtadhyayi.adhyaya7.pada3.PugantalaghupadhasyaCaSutra
import dev.panini.ashtadhyayi.adhyaya7.pada3.SarvadhatukardhadhatukayohSutra
import dev.panini.derivation.DerivationState
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana

internal fun DerivationState.liveSicIndex(): Int =
    terms.indexOfFirst { it.upadesha == "सिँच्" && it.varnas.isNotEmpty() }

/** The झल् pratyāhāra: every consonant but the semivowels and nasals (ह is झल्). */
internal val jhal: Set<Varna> = Vyanjana.entries.filter {
    it !in setOf(Vyanjana.YA, Vyanjana.VA, Vyanjana.RA, Vyanjana.LA,
        Vyanjana.NGA, Vyanjana.NYA, Vyanjana.NNA, Vyanjana.NA, Vyanjana.MA)
}.toSet()

/**
 * 8.2.1 पूर्वत्रासिद्धम्: the सिच् lopas are tripādī, so the aṅga operations of 7.2–7.3 still see सिच् and take
 * effect first: vṛddhi (7.2.1–7), guṇa (7.3.84, 7.3.86) and ईट् (7.3.96).
 */
internal fun DerivationState.angaWorkPending(): Boolean = once("angaWorkPending") { state -> ANGA_WORK.any { state.blockedSutras[it.sutra] != "3.3.1" && it.matches(state) } }

private val ANGA_WORK: List<dev.panini.derivation.DerivationSutra> = listOf(
    ArdhadhatukasyedValadehSutra,
    SiciVrddhihParasmaipadesuSutra,
    AtoLrantasyaSutra,
    VadavrajaHalantasyacahSutra,
    // 7.2.7 is optional and, being sapādasaptādhyāyī, is asked before the tripādī anyway: अगादीत्, अगदीत्.
    SarvadhatukardhadhatukayohSutra,
    PugantalaghupadhasyaCaSutra,
    AstiSicoPrkteSutra,
    LingSicavAtmanepadesuSutra,
    UshcaSutra,
    YamaramanamatamSakCaSutra,
)
