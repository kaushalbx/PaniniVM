package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.180 विप्रसम्भ्यो ड्वसंज्ञायाम्: विभु, प्रभु, सम्भु. */
object ViprasambhyoDvasamjnayamSutra : KrtAffixSutra(
    "3.2.180", "विप्रसम्भ्यो ड्वसंज्ञायाम्",
    "वि, प्र, सम् पूर्वक भू से संज्ञा न हो तो डु होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("डु"),
) {
    override fun applies(it: KrtAsk) = it.pre in setOf("वि", "प्र", "सम्") && it.upapada == null && it.root("भू") && !it.says(SAMJNA)
}
