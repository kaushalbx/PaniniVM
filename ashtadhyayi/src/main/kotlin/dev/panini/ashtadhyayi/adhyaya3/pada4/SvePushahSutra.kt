package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.40 स्वे पुषः: स्वपोषं पुष्णाति, आत्मपोषम्, गोपोषम्, पितृपोषम्, धनपोषम्. */
object SvePushahSutra : KrtAffixSutra(
    "3.4.40", "स्वे पुषः",
    "स्व, आत्मीय, ज्ञाति, धन अर्थ वाला करण उपपद रहते पुष् से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.karana && it.root("पुष्")
}
