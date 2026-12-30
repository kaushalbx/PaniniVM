package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.57 अस्यतितृषोः क्रियान्तरे कालेषु: द्व्यहात्यासं गाः पाययति, द्व्यहतर्षं गाः पाययति. */
object AsyatitrshohSutra : KrtAffixSutra(
    "3.4.57", "अस्यतितृषोः क्रियान्तरे कालेषु",
    "क्रिया के बीच में रखे काल उपपद रहते अस् और तृष् से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.karman && (it.id == "04.0106" || it.root("तृष्"))
}
