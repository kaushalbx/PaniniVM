package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.162 माने वयः: द्रुवय. */
object ManeVayahSutra : TaddhitaAffixSutra(
    "4.3.162", "माने वयः",
    "द्रु से सूत्र के अर्थ में वय होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("वय"), blocks = setOf("4.3.161", "4.3.139", "4.3.143"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("द्रु") && state.says(DerivationalEnvironment.MANA)
}
