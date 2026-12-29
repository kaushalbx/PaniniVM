package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.70 अगारान्ताट्ठन्: देवागारिक, कोष्ठागारिक, भाण्डागारिक. */
object AgarantatthanSutra : TaddhitaAffixSutra(
    "4.4.70", "अगारान्ताट्ठन्",
    "सूत्र में कहे शब्दों से प्रकृत अर्थ में ठन् होता है।",
    setOf(DerivationalMeaning.NIYUKTA), listOf("ठन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("अगार") || stem.isIn("देवागार", "कोष्ठागार", "भाण्डागार")
}
