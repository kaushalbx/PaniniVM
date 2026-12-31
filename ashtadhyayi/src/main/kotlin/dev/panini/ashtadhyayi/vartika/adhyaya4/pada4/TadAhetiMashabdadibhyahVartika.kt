package dev.panini.ashtadhyayi.vartika.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.4.1: माशब्दिक, नैत्यशब्दिक, कार्यशब्दिक, one who says so. */
object TadAhetiMashabdadibhyahVartika : TaddhitaAffixSutra(
    "vartika:4.4.1:mashabdadi", "तदाहेति माशब्दादिभ्य उपसंख्यानम्",
    "माशब्द आदि से वह ऐसा कहता है अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.TAD_AHA), listOf("ठक्"), ungoverned = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("माशब्द", "नित्यशब्द", "कार्यशब्द")
}
