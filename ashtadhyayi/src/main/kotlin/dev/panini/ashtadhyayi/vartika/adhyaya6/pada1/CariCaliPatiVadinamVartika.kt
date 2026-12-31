package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 6.1.12: चराचर, चलाचल, पतापत, वदावद, beside चर, चल, पत, वद. */
object CariCaliPatiVadinamVartika : KrtAffixSutra(
    "vartika:6.1.12:cari-cali-pati-vadinam", "चरिचलिपतिवदीनां द्वित्वमच्याक्चाभ्यासस्य",
    "अच् होने पर चर्, चल्, पत् और वद् को विकल्प से द्वित्व होता है और अभ्यास को आक् आगम होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("अच्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.upapada == null && !it.nic && it.root("चर्", "चल्", "पत्", "वद्")

    override fun rootForm(ask: KrtAsk): String? = when {
        ask.root("चर्") -> "चराचर्"
        ask.root("चल्") -> "चलाचल्"
        ask.root("पत्") -> "पतापत्"
        else -> "वदावद्"
    }
}
