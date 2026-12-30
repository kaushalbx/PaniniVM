package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.137 सोममर्हति यः: सोम्य. */
object SomamarhatiYahSutra : TaddhitaAffixSutra(
    "4.4.137", "सोममर्हति यः",
    "सोम से सूत्र के अर्थ में य होता है।",
    setOf(DerivationalMeaning.ARHATI), listOf("य"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सोम") && state.says(DerivationalEnvironment.CHANDAS)
}
