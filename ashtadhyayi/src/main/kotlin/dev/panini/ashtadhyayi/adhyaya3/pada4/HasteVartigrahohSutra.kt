package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.39 हस्ते वर्तिग्रहोः: हस्तवर्तं वर्तयति, करवर्तम्, हस्तग्राहं गृह्णाति, करग्राहम्. */
object HasteVartigrahohSutra : KrtAffixSutra(
    "3.4.39", "हस्ते वर्तिग्रहोः",
    "हाथ अर्थ वाला करण उपपद रहते वर्ति और ग्रह् से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.up("हस्त", "कर", "पाणि") && it.karana && (it.nic && it.root("वृत्") || it.root("ग्रह्"))
}
