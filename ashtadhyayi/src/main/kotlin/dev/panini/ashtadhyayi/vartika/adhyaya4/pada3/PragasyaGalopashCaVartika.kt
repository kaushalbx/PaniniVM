package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.23: प्रत्न, of old, in the Veda. */
object PragasyaGalopashCaVartika : TaddhitaAffixSutra(
    "vartika:4.3.23:pragasya-galopah", "प्रगस्य छन्दसि गलोपश्च",
    "वेद में प्रग से काल अर्थ में त्न होता है और ग का लोप होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("त्न"), blocks = setOf("4.3.23", "4.4.110"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.CHANDAS) && stem.isIn("प्रग", "प्रगे")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "प्र")
}
