package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.12 श्राद्धे शरदः: शारदिक. */
object ShraddheSharadahSutra : TaddhitaAffixSutra(
    "4.3.12", "श्राद्धे शरदः",
    "शरद् से सूत्र के अर्थ में ठञ् होता है।",
    TaddhitaArtha.shaishika, listOf("ठञ्"), blocks = setOf("4.3.16", "4.2.114", "4.3.11"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शरद्") && state.says(DerivationalEnvironment.SHRADDHA)
}
