package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.20 कृञो हेतुताच्छील्यानुलोम्येषु: शोककर, श्राद्धकर, यशस्कर. */
object KrnoHetutacchilyanulomyeshuSutra : KrtAffixSutra(
    "3.2.20", "कृञो हेतुताच्छील्यानुलोम्येषु",
    "हेतु, शील, अनुकूलता अर्थ में कर्म उपपद रहते कृ से ट होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ट"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("कृ") && it.says(HETU_SHILA_ANULOMYA)
}
