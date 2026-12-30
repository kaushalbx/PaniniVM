package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.126 आसुयुवपिरपिलपित्रपिचमश्च: आसाव्यम्, याव्यम्, वाप्यम्, राप्यम्, लाप्यम्, त्राप्यम्, आचाम्यम्; दभ् also: दाभ्यम्. */
object AsuyuvapirapilapiSutra : KrtAffixSutra(
    "3.1.126", "आसुयुवपिरपिलपित्रपिचमश्च",
    "आङ्-सु, यु, वप्, रप्, लप्, त्रप्, चम् से ण्यत् होता है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("ण्यत्"), bars = setOf("3.1.98"),
) {
    override fun applies(it: KrtAsk) = !it.nic && (it.root("सु") && it.pre == "आङ्" || it.id == "02.0027" || it.root("वप्", "रप्", "लप्", "त्रप्", "चम्", "दभ्"))
}
