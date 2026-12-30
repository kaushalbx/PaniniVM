package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.82 संज्ञायां जन्याः: जन्य. */
object SamjnayamJanyahSutra : TaddhitaAffixSutra(
    "4.4.82", "संज्ञायां जन्याः",
    "जनी से सूत्र के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.VAHATI), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("जनी") && state.says(DerivationalEnvironment.SAMJNA_VISHAYA)
}
