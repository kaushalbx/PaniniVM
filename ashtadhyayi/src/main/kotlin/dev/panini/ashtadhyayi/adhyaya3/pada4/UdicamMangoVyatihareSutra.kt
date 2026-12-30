package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.19 उदीचां माङो व्यतीहारे: अपमित्य याचते; for others याचित्वापमयते. */
object UdicamMangoVyatihareSutra : KrtAffixSutra(
    "3.4.19", "उदीचां माङो व्यतीहारे",
    "विनिमय अर्थ में मेङ् से उत्तरदेशीयों के मत से क्त्वा होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("ल्यप्"),
) {
    override fun applies(it: KrtAsk) = it.id == "01.1116" && it.pres.isNotEmpty() && it.says(DerivationalEnvironment.VYATIHARA)
    /** 6.4.70 has इ for the आ of मा at choice, and 6.1.71 then adds त्. */
    override fun rootForms(ask: KrtAsk, affix: String) = listOf("मि", "मा")
}
