package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.87 संज्ञायां कन्: वंशक, वेणुक, दण्डक. */
object SamjnayamKanP53Sutra : TaddhitaAffixSutra(
    "5.3.87", "संज्ञायां कन्",
    "सब शब्दों से सूत्र के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.HRASVA), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = true && state.says(DerivationalEnvironment.SAMJNA)
}
