package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.115 वृकाट्टेण्यण्: वार्केण्य. */
object VrkattenyanSutra : TaddhitaAffixSutra(
    "5.3.115", "वृकाट्टेण्यण्",
    "वृक से सूत्र के अर्थ में टेण्यण् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("टेण्यण्"), blocks = setOf("5.3.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वृक") && state.says(DerivationalEnvironment.AYUDHAJIVIN)
}
