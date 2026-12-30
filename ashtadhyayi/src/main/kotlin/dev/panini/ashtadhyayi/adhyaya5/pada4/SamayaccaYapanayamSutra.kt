package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.60 समयाच्च यापनायाम्: समया. */
object SamayaccaYapanayamSutra : TaddhitaAffixSutra(
    "5.4.60", "समयाच्च यापनायाम्",
    "समय से सूत्र के अर्थ में डाच् होता है।",
    setOf(DerivationalMeaning.KRNO_YOGA), listOf("डाच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("समय")
}
