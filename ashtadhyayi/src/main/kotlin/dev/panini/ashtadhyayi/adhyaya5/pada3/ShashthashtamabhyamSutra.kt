package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.50 षष्ठाष्टमाभ्यां ञ च: षाष्ठ, षष्ठ, आष्टम, अष्टम. */
object ShashthashtamabhyamSutra : TaddhitaAffixSutra(
    "5.3.50", "षष्ठाष्टमाभ्यां ञ च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ञ और अन् होता है।",
    setOf(DerivationalMeaning.PURANA_BHAGA), listOf("ञ", "अन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("षष्ठ", "अष्टम") && !state.says(DerivationalEnvironment.CHANDAS)
}
