package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.103 वर्णौ वुक्: कान्थक. */
object VarnauVukSutra : TaddhitaAffixSutra(
    "4.2.103", "वर्णौ वुक्",
    "कन्था से सूत्र के अर्थ में वुक् होता है।",
    TaddhitaArtha.shaishika, listOf("वुक्"), blocks = setOf("4.2.102", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कन्था") && state.says(DerivationalEnvironment.VARNU)
}
