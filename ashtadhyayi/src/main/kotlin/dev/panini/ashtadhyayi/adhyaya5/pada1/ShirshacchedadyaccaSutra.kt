package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.65 शीर्षच्छेदाद्यच्च: शीर्षच्छेद्य, शैर्षच्छेदिक. */
object ShirshacchedadyaccaSutra : TaddhitaAffixSutra(
    "5.1.65", "शीर्षच्छेदाद्यच्च",
    "शीर्षच्छेद से प्रकृत अर्थ में यत् और ठक् होता है।",
    setOf(DerivationalMeaning.ARHATI), listOf("यत्", "ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शीर्षच्छेद")
}
