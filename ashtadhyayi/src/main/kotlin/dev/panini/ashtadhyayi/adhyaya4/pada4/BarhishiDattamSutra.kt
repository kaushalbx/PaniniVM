package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.119 बर्हिषि दत्तम्: बर्हिष्य. */
object BarhishiDattamSutra : TaddhitaAffixSutra(
    "4.4.119", "बर्हिषि दत्तम्",
    "बर्हिस् से सूत्र के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.DATTA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("बर्हिस्") && state.says(DerivationalEnvironment.CHANDAS)
}
