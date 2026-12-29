package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.71 छन्दसो यदणौ: छन्दस्य, छान्दस. */
object ChandasoYadanauSutra : TaddhitaAffixSutra(
    "4.3.71", "छन्दसो यदणौ",
    "छन्दस् से प्रकृत अर्थ में यत् और अण् होता है।",
    setOf(DerivationalMeaning.VYAKHYANA), listOf("यत्", "अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("छन्दस्")
}
