package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.74 योजनं गच्छति: यौजनिक. */
object YojanamGacchatiSutra : TaddhitaAffixSutra(
    "5.1.74", "योजनं गच्छति",
    "योजन से उसे जाने वाले के अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.YATI), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("योजन")
}
