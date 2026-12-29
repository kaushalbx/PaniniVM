package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.38 आक्रन्दाट्ठञ्च: आक्रन्दिक. */
object AkrandatthancaSutra : TaddhitaAffixSutra(
    "4.4.38", "आक्रन्दाट्ठञ्च",
    "आक्रन्द से उस पर दौड़ने वाले के अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.DHAVATI), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("आक्रन्द")
}
