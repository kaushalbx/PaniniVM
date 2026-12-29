package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.18 अण् कुटिलिकायाः: कौटिलिक. */
object AnKutilikayahSutra : TaddhitaAffixSutra(
    "4.4.18", "अण् कुटिलिकायाः",
    "कुटिलिका से उससे ले जाने वाले के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.HARATI), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कुटिलिका")
}
