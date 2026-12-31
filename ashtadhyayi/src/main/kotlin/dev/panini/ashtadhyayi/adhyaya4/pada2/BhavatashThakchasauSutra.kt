package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.115 भवतष्ठक्छसौ: भावत्क, भवदीय. The participle भवत् of भू takes अण् (भावत). */
object BhavatashThakchasauSutra : TaddhitaAffixSutra(
    "4.2.115", "भवतष्ठक्छसौ",
    "भवत् (सर्वनाम) से शैषिक अर्थों में ठक् और छस् होते हैं।",
    TaddhitaArtha.shaishika, listOf("छस्", "ठक्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("भवत्", "भवती") && "शतृँ" !in stem.sourceSuffixUpadeshas && "शतृ" !in stem.sourceSuffixUpadeshas
}
