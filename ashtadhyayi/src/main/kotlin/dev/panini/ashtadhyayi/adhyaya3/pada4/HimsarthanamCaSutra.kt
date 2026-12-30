package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.48 हिंसार्थानां च समानकर्मकाणाम्: दण्डोपघातं गाः कालयति, दण्डताडम्. */
object HimsarthanamCaSutra : KrtAffixSutra(
    "3.4.48", "हिंसार्थानां च समानकर्मकाणाम्",
    "तृतीयान्त उपपद रहते हिंसार्थक धातु से, मुख्य क्रिया का कर्म वही होने पर, णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.karana && (it.root("हन्") && it.pres.isNotEmpty() || it.root("तड्"))
}
