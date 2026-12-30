package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.79 एकधुराल्लुक् च: एकधुर, एकधुरीण. */
object EkadhurallukCaSutra : TaddhitaAffixSutra(
    "4.4.79", "एकधुराल्लुक् च",
    "एकधुरा से सूत्र के अर्थ में ख होता है।",
    setOf(DerivationalMeaning.VAHATI), listOf("ख"), lukToo = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("एकधुरा")
}
