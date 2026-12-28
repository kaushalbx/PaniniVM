package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.92 कर्मण्यग्न्याख्यायाम्: श्येनचित्, कङ्कचित्. */
object KarmanyAgnyakhyayamSutra : KrtAffixSutra(
    "3.2.92", "कर्मण्यग्न्याख्यायाम्",
    "अग्नि के नाम में कर्म उपपद रहते चि से कर्म में क्विप् होता है।",
    senses = setOf(DerivationalMeaning.KARMAN_ARTHA),
    affixes = listOf("क्विप्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("चि") && it.says(AGNI_AKHYA)
}
