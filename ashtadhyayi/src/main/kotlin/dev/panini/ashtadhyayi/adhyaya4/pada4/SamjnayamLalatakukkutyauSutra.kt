package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.46 संज्ञायां ललाटकुक्कुट्यौ पश्यति: लालाटिक, कौक्कुटिक. */
object SamjnayamLalatakukkutyauSutra : TaddhitaAffixSutra(
    "4.4.46", "संज्ञायां ललाटकुक्कुट्यौ पश्यति",
    "ललाट, कुक्कुटी से उसे देखने वाले की संज्ञा के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.PASHYATI), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ललाट", "कुक्कुटी")
}
