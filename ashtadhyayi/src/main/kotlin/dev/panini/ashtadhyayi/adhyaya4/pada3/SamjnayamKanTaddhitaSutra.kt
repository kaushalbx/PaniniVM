package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.147 संज्ञायां कन्: पिष्टक. */
object SamjnayamKanTaddhitaSutra : TaddhitaAffixSutra(
    "4.3.147", "संज्ञायां कन्",
    "पिष्ट से प्रकृत अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पिष्ट") && state.says(DerivationalEnvironment.SAMJNA_VISHAYA)
}
