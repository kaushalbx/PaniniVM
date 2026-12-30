package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.33 कालाच्च: कालक. */
object KalaccaSutra : TaddhitaAffixSutra(
    "5.4.33", "कालाच्च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("काल") && (state.says(DerivationalEnvironment.ANITYA) || state.says(DerivationalEnvironment.RANGA_RAKTA))
}
