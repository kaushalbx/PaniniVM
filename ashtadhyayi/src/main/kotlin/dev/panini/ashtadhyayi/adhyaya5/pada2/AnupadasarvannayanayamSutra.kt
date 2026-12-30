package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.9 अनुपदसर्वान्नायानयं बद्धाभक्षयतिनेयेषु: अनुपदीन, सर्वान्नीन, अयानयीन. */
object AnupadasarvannayanayamSutra : TaddhitaAffixSutra(
    "5.2.9", "अनुपदसर्वान्नायानयं बद्धाभक्षयतिनेयेषु",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ख होता है।",
    setOf(DerivationalMeaning.BADDHA, DerivationalMeaning.BHAKSHAYATI, DerivationalMeaning.NEYA), listOf("ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = when (state.context.requestedMeaning) { DerivationalMeaning.BADDHA -> stem.isIn("अनुपद"); DerivationalMeaning.BHAKSHAYATI -> stem.isIn("सर्वान्न"); else -> stem.isIn("अयानय") }
}
