package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.21 अपमित्ययाचिताभ्यां कक्कनौ: आपमित्यक, याचितक. */
object ApamityayacitabhyamSutra : TaddhitaAffixSutra(
    "4.4.21", "अपमित्ययाचिताभ्यां कक्कनौ",
    "अपमित्य, याचित से प्रकृत अर्थ में कक् होता है।",
    setOf(DerivationalMeaning.NIRVRTTA), listOf("कक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अपमित्य", "याचित")

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(when (stem.surface) {
        "याचित" -> "कन्"
        else -> "कक्"
    })
}
