package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.26 प्रावृषष्ठप्: प्रावृषिक. */
object PravrshashThapSutra : TaddhitaAffixSutra(
    "4.3.26", "प्रावृषष्ठप्",
    "प्रावृष् से जात अर्थ में ठप् होता है।",
    setOf(DerivationalMeaning.JATA), listOf("ठप्"), blocks = setOf("4.3.17", "4.2.114", "4.3.11"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("प्रावृष्")
}
