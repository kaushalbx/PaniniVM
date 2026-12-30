package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.125 अवृद्धादपि बहुवचनविषयात्: आङ्गक, वाङ्गक, कालिङ्गक. */
object AvrddhadapiBahuvacanavishayatSutra : TaddhitaAffixSutra(
    "4.2.125", "अवृद्धादपि बहुवचनविषयात्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में वुञ् होता है।",
    TaddhitaArtha.shaishika, listOf("वुञ्"), blocks = setOf("4.2.138", "4.2.124", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.JANAPADA_DESHA) && state.says(DerivationalEnvironment.BAHUVACANA_VISHAYA)
}
