package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.132 कौपिञ्जलहास्तिपदादण्: कौपिञ्जल, हास्तिपद. */
object KaupinjalahastipadadanSutra : TaddhitaAffixSutra(
    "4.3.132", "कौपिञ्जलहास्तिपदादण्",
    "कौपिञ्जल, हास्तिपद से सूत्र के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.TASYEDAM), listOf("अण्"), blocks = setOf("4.3.126", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कौपिञ्जल", "हास्तिपद")
}
