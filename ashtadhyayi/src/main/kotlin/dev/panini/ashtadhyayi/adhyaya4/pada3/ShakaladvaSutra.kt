package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.128 शाकलाद्वा: शाकल, शाकलक. */
object ShakaladvaSutra : TaddhitaAffixSutra(
    "4.3.128", "शाकलाद्वा",
    "शाकल से सूत्र के अर्थ में अण् विकल्प से होता है।",
    setOf(DerivationalMeaning.TASYEDAM), listOf("अण्"), vibhasha = true, blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शाकल") && state.says(DerivationalEnvironment.SANGHA_ANKA)
}
