package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.66 पर्याप्तिवचनेष्वलमर्थेषु: पर्याप्तो भोक्तुम्, समर्थो भोक्तुम्, अलं भोक्तुम्. */
object ParyaptivacaneshuSutra : KrtAffixSutra(
    "3.4.66", "पर्याप्तिवचनेष्वलमर्थेषु",
    "सामर्थ्यपूर्णता-वाचक शब्दों के योग में तुमुन् होता है।",
    senses = setOf(DerivationalMeaning.TUMARTHA),
    affixes = listOf("तुमुन्"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.ALAMARTHA)
}
