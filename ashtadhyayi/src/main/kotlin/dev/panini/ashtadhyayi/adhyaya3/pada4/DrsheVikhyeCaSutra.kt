package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.11 दृशे विख्ये च: दृशे विश्वाय सूर्यम्, विख्ये त्वा हरामि. */
object DrsheVikhyeCaSutra : KrtAffixSutra(
    "3.4.11", "दृशे विख्ये च",
    "वेद में दृशे और विख्ये निपातित हैं।",
    senses = setOf(DerivationalMeaning.TUMARTHA),
    affixes = listOf("के"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.CHANDAS) && it.affix == null && (it.root("दृश्") && it.pres.isEmpty() || it.root("ख्या") && it.pre == "वि")
    override fun readyForm(ask: KrtAsk) = if (ask.root("दृश्")) "दृशे" else "विख्ये"
}
