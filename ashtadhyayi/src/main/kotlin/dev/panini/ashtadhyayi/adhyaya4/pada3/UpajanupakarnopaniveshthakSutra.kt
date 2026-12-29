package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.40 उपजानूपकर्णोपनीवेष्ठक्: औपजानुक, औपकर्णिक, औपनीविक. */
object UpajanupakarnopaniveshthakSutra : TaddhitaAffixSutra(
    "4.3.40", "उपजानूपकर्णोपनीवेष्ठक्",
    "उपजानु, उपकर्ण, उपनीवि से वहाँ प्रायः होने वाले के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.PRAYABHAVA), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("उपजानु", "उपकर्ण", "उपनीवि")
}
