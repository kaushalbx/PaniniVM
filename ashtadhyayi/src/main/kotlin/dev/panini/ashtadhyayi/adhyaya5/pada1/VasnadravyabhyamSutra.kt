package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.51 वस्नद्रव्याभ्यां ठन्कनौ: वस्निक, द्रव्यक. */
object VasnadravyabhyamSutra : TaddhitaAffixSutra(
    "5.1.51", "वस्नद्रव्याभ्यां ठन्कनौ",
    "वस्न, द्रव्य से उसे ले जाने या ढोने वाले के अर्थ में ठन् होता है।",
    setOf(DerivationalMeaning.HARATI_VAHATI), listOf("ठन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वस्न", "द्रव्य")

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(when (stem.surface) {
        "द्रव्य" -> "कन्"
        else -> "ठन्"
    })
}
