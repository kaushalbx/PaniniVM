package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.112 भृञोऽसंज्ञायाम्: भृत्याः कर्मकराः; but भार्यो नाम क्षत्रियः. After सम् it is optional: संभृत्याः, संभार्याः. */
object BhrnoSamjnayamSutra : KrtAffixSutra(
    "3.1.112", "भृञोऽसंज्ञायाम्",
    "संज्ञा न हो तो भृञ् से क्यप् होता है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("क्यप्"),
) {
    override fun applies(it: KrtAsk) = it.root("भृ") && !it.nic && !it.says(DerivationalEnvironment.SAMJNA)
    override fun leavesGeneral(ask: KrtAsk) = ask.pre == "सम्"
}
