package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.21 हेमन्ताच्च: हैमन्तिक. */
object HemantaccaSutra : TaddhitaAffixSutra(
    "4.3.21", "हेमन्ताच्च",
    "हेमन्त से सूत्र के अर्थ में ठञ् होता है।",
    TaddhitaArtha.shaishika, listOf("ठञ्"), blocks = setOf("4.3.16", "4.4.110", "4.3.22", "4.2.114", "4.3.11"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("हेमन्त") && state.says(DerivationalEnvironment.CHANDAS)
}
