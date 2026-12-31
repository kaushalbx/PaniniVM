package dev.panini.ashtadhyayi.vartika.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** Vārttika on 4.2.138: देवकीय. */
object DevasyaCaVartika : TaddhitaAffixSutra(
    "vartika:4.2.138:devasya-ca", "देवस्य चेति वक्तव्यम्",
    "देव से शैषिक अर्थ में छ होता है और कुक् आगम होता है।",
    TaddhitaArtha.shaishika, listOf("छ"), vibhasha = true, blocks = setOf("4.2.114", "4.3.120"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("देव")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemGains(stem, Vyanjana.KA)
}
