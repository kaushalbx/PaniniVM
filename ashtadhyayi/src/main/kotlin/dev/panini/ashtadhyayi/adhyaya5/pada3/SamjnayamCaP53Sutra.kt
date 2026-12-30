package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.97 संज्ञायां च: अश्वक, उष्ट्रक, गर्दभक. */
object SamjnayamCaP53Sutra : TaddhitaAffixSutra(
    "5.3.97", "संज्ञायां च",
    "सब शब्दों से सूत्र के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.IVARTHA), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = true && state.says(DerivationalEnvironment.SAMJNA)
}
