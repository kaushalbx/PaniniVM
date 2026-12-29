package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.140 अहंशुभमोर्युस्: अहंयु, शुभंयु. */
object AhamshubhamorYusSutra : TaddhitaAffixSutra(
    "5.2.140", "अहंशुभमोर्युस्",
    "अहम् और शुभम् से मत्वर्थ में युस् होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("युस्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अहम्", "शुभम्")
}
