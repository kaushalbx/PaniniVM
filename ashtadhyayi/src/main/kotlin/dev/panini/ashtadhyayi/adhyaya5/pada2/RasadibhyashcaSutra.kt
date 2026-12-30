package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.95 रसादिभ्यश्च: रसवत्, रूपवत्, गन्धवत्, स्पर्शवत्, शब्दवत्, स्नेहवत्. */
object RasadibhyashcaSutra : TaddhitaAffixSutra(
    "5.2.95", "रसादिभ्यश्च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में मतुप् होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("मतुँप्"), blocks = setOf("5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(177)
}
