package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.74 आवसथात् ष्ठल्: आवसथिक. */
object AvasathatShthalSutra : TaddhitaAffixSutra(
    "4.4.74", "आवसथात् ष्ठल्",
    "आवसथ से वहाँ रहने वाले के अर्थ में ष्ठल् होता है।",
    setOf(DerivationalMeaning.VASATI), listOf("ष्ठल्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("आवसथ")
}
