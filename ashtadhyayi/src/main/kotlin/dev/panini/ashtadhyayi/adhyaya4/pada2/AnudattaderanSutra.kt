package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.44 अनुदात्तादेरञ्: कापोत, मायूर, तैत्तिर. */
object AnudattaderanSutra : TaddhitaAffixSutra(
    "4.2.44", "अनुदात्तादेरञ्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अञ् होता है।",
    setOf(DerivationalMeaning.SAMUHA), listOf("अञ्"), blocks = setOf("4.2.39", "4.2.47"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.ANUDATTADI)
}
