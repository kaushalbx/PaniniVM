package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.127 सङ्घाङ्कलक्षणेष्वञ्यञिञामण्: बैद, गार्ग, दाक्ष. */
object SanghankalakshaneshvanyaninamanSutra : TaddhitaAffixSutra(
    "4.3.127", "सङ्घाङ्कलक्षणेष्वञ्यञिञामण्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.TASYEDAM), listOf("अण्"), blocks = setOf("4.3.126", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.madeWith("अञ्", "यञ्", "इञ्") && state.says(DerivationalEnvironment.SANGHA_ANKA)
}
