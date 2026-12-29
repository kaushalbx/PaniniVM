package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.22 आग्रहायण्यश्वत्थाट्ठक्: आग्रहायणिक, आश्वत्थिक. */
object AgrahayanyashvatthatThakSutra : TaddhitaAffixSutra(
    "4.2.22", "आग्रहायण्यश्वत्थाट्ठक्",
    "आग्रहायणी और अश्वत्थ से मास आदि अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.PAURNAMASI), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("आग्रहायणी", "अश्वत्थ")
}
