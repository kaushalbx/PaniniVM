package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.152 तालादिभ्योऽण्: ताल, श्यामाक. */
object TaladibhyonSutra : TaddhitaAffixSutra(
    "4.3.152", "तालादिभ्योऽण्",
    "ताल, बार्हिण, इन्द्रालिश, इन्द्रादृश आदि से प्रकृत अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ताल", "बार्हिण", "इन्द्रालिश", "इन्द्रादृश", "इन्द्रायुध", "चाप", "श्यामाक", "पीयूक्षा")
}
