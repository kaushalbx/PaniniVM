package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.88 इष्टादिभ्यश्च: इष्टिन्, पूर्तिन्. */
object IshtadibhyashCaSutra : TaddhitaAffixSutra(
    "5.2.88", "इष्टादिभ्यश्च",
    "इष्ट आदि से, इसने किया इस अर्थ में, इनि होता है।",
    setOf(DerivationalMeaning.ANENA), listOf("इनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(176)
}
