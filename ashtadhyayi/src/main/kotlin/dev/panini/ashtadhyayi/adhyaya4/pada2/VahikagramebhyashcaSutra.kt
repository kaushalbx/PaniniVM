package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.117 वाहीकग्रामेभ्यश्च: शाकलिक, मान्थविक. */
object VahikagramebhyashcaSutra : TaddhitaAffixSutra(
    "4.2.117", "वाहीकग्रामेभ्यश्च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ठञ् और ञिठ होता है।",
    TaddhitaArtha.shaishika, listOf("ठञ्", "ञिठ"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isVrddhaStem() && state.says(DerivationalEnvironment.VAHIKA_GRAMA)
}
