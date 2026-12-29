package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.103 कर्मण उकञ्: कार्मुक. */
object KarmanaUkanSutra : TaddhitaAffixSutra(
    "5.1.103", "कर्मण उकञ्",
    "कर्मन् से उसके लिए समर्थ के अर्थ में उकञ् होता है।",
    setOf(DerivationalMeaning.TASMAI_PRABHAVATI), listOf("उकञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कर्मन्")
}
