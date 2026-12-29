package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.24 तस्य पाकमूले पील्वादिकर्णादिभ्यः कुणब्जाहचौ: पीलुकुण, कर्णजाह. */
object TasyaPakamuleSutra : TaddhitaAffixSutra(
    "5.2.24", "तस्य पाकमूले पील्वादिकर्णादिभ्यः कुणब्जाहचौ",
    "पीलु आदि से पाक के अर्थ में कुणप् और कर्ण आदि से मूल के अर्थ में जाहच् होता है।",
    setOf(DerivationalMeaning.PAKA, DerivationalMeaning.MULA), listOf("कुणप्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = if (state.context.requestedMeaning == DerivationalMeaning.PAKA) stem.inGana(170) else stem.inGana(171)
    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (state.context.requestedMeaning == DerivationalMeaning.PAKA) "कुणप्" else "जाहच्")
}
