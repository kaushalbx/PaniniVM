package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.78 ऋतष्ठञ्: हौतृक, भ्रातृक. */
object RtashThanySutra : TaddhitaAffixSutra(
    "4.3.78", "ऋतष्ठञ्",
    "ऋकारान्त विद्या-योनि-सम्बन्धी से तत आगत अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.TATAH_AGATA), listOf("ठञ्"), blocks = setOf("4.3.77", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.VIDYA_YONI_SAMBANDHA) && stem.varnas.lastOrNull() == dev.panini.shiksha.Svara.R
}
