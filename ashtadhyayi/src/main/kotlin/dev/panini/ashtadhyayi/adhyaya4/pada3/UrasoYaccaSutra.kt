package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.114 उरसो यच्च: उरस्य, उरस्तः. */
object UrasoYaccaSutra : TaddhitaAffixSutra(
    "4.3.114", "उरसो यच्च",
    "उरस् से उसके साथ एक दिशा वाले के अर्थ में यत् और तसिँ होता है।",
    setOf(DerivationalMeaning.EKADIK), listOf("यत्", "तसिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("उरस्")
}
