package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.107 शर्करादिभ्योऽण्: शार्कर, कापालिक. */
object SharkaradibhyonSutra : TaddhitaAffixSutra(
    "5.3.107", "शर्करादिभ्योऽण्",
    "शर्करा आदि से उसके समान के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.IVARTHA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(192)
}
