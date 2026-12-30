package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 4.1.159 पुत्रान्तादन्यतरस्याम्: the फिञ् of 4.1.157 may put कुक् at the end of a stem in पुत्र: गार्गीपुत्रकायणि beside गार्गीपुत्रायणि. */
object PutrantadAnyatarasyamSutra : TaddhitaAffixSutra(
    "4.1.159", "पुत्रान्तादन्यतरस्याम्",
    "पुत्रान्त से फिञ् परे कुक् आगम विकल्प से होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("फिञ्"), vibhasha = true, blocks = setOf("4.1.157", "4.1.95"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isVrddhaStem() && stem.endsWith("पुत्र")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemGains(stem, dev.panini.shiksha.Vyanjana.KA, dev.panini.shiksha.Svara.A)
}
