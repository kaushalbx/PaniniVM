package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.63 वर्गान्ताच्च: कवर्गीय, चवर्गीय. */
object VargantacCaSutra : TaddhitaAffixSutra(
    "4.3.63", "वर्गान्ताच्च",
    "वर्ग-अन्त से तत्र भव अर्थ में छ होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("छ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("वर्ग")
}
