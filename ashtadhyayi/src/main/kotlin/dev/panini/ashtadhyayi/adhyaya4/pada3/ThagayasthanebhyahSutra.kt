package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.75 ठगायस्थानेभ्यः: शौल्कशालिक, आकरिक, आपणिक. */
object ThagayasthanebhyahSutra : TaddhitaAffixSutra(
    "4.3.75", "ठगायस्थानेभ्यः",
    "शुल्कशाला, आकर, आपण से प्रकृत अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.TATAH_AGATA), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शुल्कशाला", "आकर", "आपण")
}
