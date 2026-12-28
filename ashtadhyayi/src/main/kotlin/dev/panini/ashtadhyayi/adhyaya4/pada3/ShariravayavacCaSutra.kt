package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.55 शरीरावयवाच्च: दन्त्य, कर्ण्य, ओष्ठ्य. */
object ShariravayavacCaSutra : TaddhitaAffixSutra(
    "4.3.55", "शरीरावयवाच्च",
    "शरीर के अवयववाची से तत्र भव अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("यत्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.SHARIRAVAYAVA)
}
