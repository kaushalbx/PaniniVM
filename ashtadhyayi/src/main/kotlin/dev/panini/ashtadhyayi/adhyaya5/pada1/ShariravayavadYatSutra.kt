package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.6 शरीरावयवाद्यत्: दन्त्य, कण्ठ्य, ओष्ठ्य. */
object ShariravayavadYatSutra : TaddhitaAffixSutra(
    "5.1.6", "शरीरावयवाद्यत्",
    "शरीर के अवयववाची से हित अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.HITA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.SHARIRAVAYAVA)
}
