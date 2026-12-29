package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.38 प्रज्ञादिभ्यश्च: प्राज्ञ, वाणिज, दैवत. */
object PrajnadibhyashCaSutra : TaddhitaAffixSutra(
    "5.4.38", "प्रज्ञादिभ्यश्च",
    "प्रज्ञ आदि से स्वार्थ में अण् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(200)
}
