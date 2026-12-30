package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.140 वसोः समूहे च: वसव्य. */
object VasohSamuheCaSutra : TaddhitaAffixSutra(
    "4.4.140", "वसोः समूहे च",
    "वसु से सूत्र के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.SAMUHA, DerivationalMeaning.VIKARA), listOf("यत्"), blocks = setOf("4.3.143", "4.3.150", "4.3.139"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वसु") && state.says(DerivationalEnvironment.CHANDAS)
}
