package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.35 कर्मणि घटोऽठच्: कर्मठ. */
object KarmaniGhatotSutra : TaddhitaAffixSutra(
    "5.2.35", "कर्मणि घटोऽठच्",
    "कर्मन् से उसमें लगे रहने वाले के अर्थ में अठच् होता है।",
    setOf(DerivationalMeaning.GHATATE), listOf("अठच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कर्मन्")
}
