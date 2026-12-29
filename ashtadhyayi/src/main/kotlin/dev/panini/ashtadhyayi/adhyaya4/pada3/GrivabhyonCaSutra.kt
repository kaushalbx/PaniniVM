package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.57 ग्रीवाभ्योऽण् च: ग्रैव, ग्रैवेय. */
object GrivabhyonCaSutra : TaddhitaAffixSutra(
    "4.3.57", "ग्रीवाभ्योऽण् च",
    "ग्रीवा से प्रकृत अर्थ में अण् और ढञ् होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("अण्", "ढञ्"), blocks = setOf("4.3.55"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ग्रीवा")
}
