package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.88 मूलमस्यावर्हि: मूल्य. */
object MulamasyavarhiSutra : TaddhitaAffixSutra(
    "4.4.88", "मूलमस्यावर्हि",
    "मूल से उखाड़ने योग्य मूल वाले के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.AVARHIN), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मूल")
}
