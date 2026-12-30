package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.20 वसन्ताच्च: वासन्तिक. */
object VasantaccaSutra : TaddhitaAffixSutra(
    "4.3.20", "वसन्ताच्च",
    "वसन्त से सूत्र के अर्थ में ठञ् होता है।",
    TaddhitaArtha.shaishika, listOf("ठञ्"), blocks = setOf("4.3.16", "4.4.110", "4.2.114", "4.3.11"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वसन्त") && state.says(DerivationalEnvironment.CHANDAS)
}
