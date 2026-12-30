package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.133 हस्ताज्जातौ. */
object HastajjatauSutra : TaddhitaAffixSutra(
    "5.2.133", "हस्ताज्जातौ",
    "हस्त से सूत्र के अर्थ में इनि होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("इनिँ"), blocks = setOf("5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("हस्त") && state.says(DerivationalEnvironment.JATI)
}
