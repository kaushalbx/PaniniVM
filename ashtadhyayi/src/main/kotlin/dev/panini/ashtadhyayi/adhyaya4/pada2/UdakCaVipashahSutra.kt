package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.74 उदक् च विपाशः: दात्त, गौप्त. */
object UdakCaVipashahSutra : TaddhitaAffixSutra(
    "4.2.74", "उदक् च विपाशः",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अञ् होता है।",
    TaddhitaArtha.caturartha, listOf("अञ्"), blocks = setOf("4.2.73"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.KUPA) && state.says(DerivationalEnvironment.VIPASH_UTTARA)
}
