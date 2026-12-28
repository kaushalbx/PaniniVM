package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.3.127 कर्तृकर्मणोश्च भूकृञोः: ईषदाढ्यंभव, दुराढ्यंभव, स्वाढ्यंकर. */
object KartrkarmanoshCaBhukrnohSutra : KrtAffixSutra(
    "3.3.127", "कर्तृकर्मणोश्च भूकृञोः",
    "ईषत्, दुस्, सु के साथ कर्ता या कर्म उपपद रहते भू, कृ से खल् होता है।",
    senses = setOf(DerivationalMeaning.KRCCHRAKRCCHRA),
    affixes = listOf("खल्"),
) {
    override fun applies(it: KrtAsk) = it.outer in setOf("ईषत्", "दुस्", "सु") && (it.kartrUpapada && it.root("भू") || it.karman && it.root("कृ"))
}
