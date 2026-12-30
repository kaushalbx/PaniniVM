package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.115 भिद्योद्ध्यौ नदे: भिनत्ति कूलं भिद्यः, उज्झत्युदकमुद्ध्यः. */
object BhidyoddhyauNadeSutra : KrtAffixSutra(
    "3.1.115", "भिद्योद्ध्यौ नदे",
    "नद अर्थ में भिद् और उज्झ् से क्यप् निपातित है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("क्यप्"),
) {
    override fun applies(it: KrtAsk) = it.root("भिद्", "उज्झ्") && it.pres.isEmpty() && it.says(DerivationalEnvironment.NADI)
    override fun readyForm(ask: KrtAsk) = if (ask.root("भिद्")) "भिद्य" else "उद्ध्य"
}
