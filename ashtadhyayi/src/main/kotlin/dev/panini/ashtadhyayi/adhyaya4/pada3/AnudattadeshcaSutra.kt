package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.140 अनुदात्तादेश्च: दाधित्थ, कापित्थ, माहित्थ. */
object AnudattadeshcaSutra : TaddhitaAffixSutra(
    "4.3.140", "अनुदात्तादेश्च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अञ् होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("अञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.ANUDATTADI)
}
