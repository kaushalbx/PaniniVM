package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.77 विद्यायोनिसंबन्धेभ्यो वुञ्: औपाध्यायक, आचार्यक, मातुलक. */
object VidyayonisambandhebhyoVunySutra : TaddhitaAffixSutra(
    "4.3.77", "विद्यायोनिसंबन्धेभ्यो वुञ्",
    "विद्या या योनि के सम्बन्धी से तत आगत अर्थ में वुञ् होता है।",
    setOf(DerivationalMeaning.TATAH_AGATA), listOf("वुञ्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.VIDYA_YONI_SAMBANDHA)
}
