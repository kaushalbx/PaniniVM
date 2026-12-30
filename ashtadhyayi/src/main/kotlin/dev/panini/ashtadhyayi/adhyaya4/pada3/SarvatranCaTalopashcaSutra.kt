package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.22 सर्वत्राण् च तलोपश्च: हैमन, हैमन्त. */
object SarvatranCaTalopashcaSutra : TaddhitaAffixSutra(
    "4.3.22", "सर्वत्राण् च तलोपश्च",
    "हेमन्त से सूत्र के अर्थ में अण् विकल्प से होता है।",
    TaddhitaArtha.shaishika, listOf("अण्"), vibhasha = true, blocks = setOf("4.3.16", "4.2.114", "4.3.11"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("हेमन्त") ||
        stem.endsWith("हेमन्त") && state.says(DerivationalEnvironment.AVAYAVA_VACANA) // पूर्वहैमनम्

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = if (stem.isIn("हेमन्त") || stem.endsWith("हेमन्त")) state.stemGains(stem, dropping = 2) else state
}
