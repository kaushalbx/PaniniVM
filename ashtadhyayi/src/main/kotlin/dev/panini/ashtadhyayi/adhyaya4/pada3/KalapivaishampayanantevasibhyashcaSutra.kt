package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.104 कलापिवैशम्पायनान्तेवासिभ्यश्च: हारिद्रविन्, तौम्बुरविन्, औलपिन्, आलम्बिन्, पालङ्गिन्, कामलिन्. */
object KalapivaishampayanantevasibhyashcaSutra : TaddhitaAffixSutra(
    "4.3.104", "कलापिवैशम्पायनान्तेवासिभ्यश्च",
    "हरिद्रु, तुम्बुरु, उलप, आलम्बि से सूत्र के अर्थ में णिनि होता है।",
    setOf(DerivationalMeaning.PROKTA), listOf("णिनिँ"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("हरिद्रु", "तुम्बुरु", "उलप", "आलम्बि", "पलङ्ग", "कमल", "ऋचाभ", "आरुणि", "ताण्ड्य", "श्यामायन")
}
