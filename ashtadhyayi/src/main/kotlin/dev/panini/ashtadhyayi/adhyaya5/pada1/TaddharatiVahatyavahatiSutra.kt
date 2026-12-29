package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.50 तद्धरति वहत्यावहति भाराद्वंशादिभ्यः: वांशभारिक, कौटजभारिक. */
object TaddharatiVahatyavahatiSutra : TaddhitaAffixSutra(
    "5.1.50", "तद्धरति वहत्यावहति भाराद्वंशादिभ्यः",
    "वंशभार, कुटजभार, बल्वजभार से उसे ले जाने या ढोने वाले के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.HARATI_VAHATI), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वंशभार", "कुटजभार", "बल्वजभार")
}
