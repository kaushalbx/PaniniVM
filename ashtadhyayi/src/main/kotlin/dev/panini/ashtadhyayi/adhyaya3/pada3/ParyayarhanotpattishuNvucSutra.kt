package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.111 पर्यायार्हर्णोत्पत्तिषु ण्वुच्: शायिका. */
object ParyayarhanotpattishuNvucSutra : KrtAffixSutra(
    "3.3.111", "पर्यायार्हर्णोत्पत्तिषु ण्वुच्",
    "बारी, योग्यता, ऋण, उत्पत्ति में ण्वुच् होता है।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("ण्वुच्"), bars = setOf("3.3.103"),
) {
    override fun applies(it: KrtAsk) = it.says(PARYAYA)
}
