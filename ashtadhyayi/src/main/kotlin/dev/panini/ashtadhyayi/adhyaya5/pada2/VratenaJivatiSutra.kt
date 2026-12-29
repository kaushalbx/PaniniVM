package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.21 व्रातेन जीवति: व्रातीन. */
object VratenaJivatiSutra : TaddhitaAffixSutra(
    "5.2.21", "व्रातेन जीवति",
    "व्रात से उससे जीने वाले के अर्थ में खञ् होता है।",
    setOf(DerivationalMeaning.JIVATI), listOf("खञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("व्रात")
}
