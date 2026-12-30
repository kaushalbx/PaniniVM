package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.88 वर्षाल्लुक् च: द्विवर्षीण, द्विवार्षिक, द्विवर्ष. */
object VarshallukCaSutra : TaddhitaAffixSutra(
    "5.1.88", "वर्षाल्लुक् च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ख और ठञ् होता है।",
    setOf(DerivationalMeaning.NIRVRTTA, DerivationalMeaning.ADHISHTADI), listOf("ख", "ठञ्"), lukToo = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.DVIGU) && stem.endsWith("वर्ष")
}
