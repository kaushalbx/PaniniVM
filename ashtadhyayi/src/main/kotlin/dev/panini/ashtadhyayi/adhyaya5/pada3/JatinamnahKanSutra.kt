package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.81 जातिनाम्नः कन्: व्याघ्रक, सिंहक, शरभक. */
object JatinamnahKanSutra : TaddhitaAffixSutra(
    "5.3.81", "जातिनाम्नः कन्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में कन् विकल्प से होता है।",
    setOf(DerivationalMeaning.ANUKAMPA, DerivationalMeaning.NITI), listOf("कन्"), vibhasha = true, blocks = setOf("5.3.78", "5.3.79"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.MANUSHYA_NAMAN) && state.says(DerivationalEnvironment.JATI)
}
