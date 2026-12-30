package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.12 शकि णमुल्कमुलौ: अग्निं वै देवा विभाजं नाशक्नुवन्, अपलुपं नाशक्नोत्. */
object ShakiNamulkamulauSutra : KrtAffixSutra(
    "3.4.12", "शकि णमुल्कमुलौ",
    "वेद में शक् के योग में तुमर्थ में णमुल् और कमुल् होते हैं।",
    senses = setOf(DerivationalMeaning.TUMARTHA),
    affixes = listOf("णमुल्", "कमुल्"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.CHANDAS) && it.says(DerivationalEnvironment.SHAKTI)
}
