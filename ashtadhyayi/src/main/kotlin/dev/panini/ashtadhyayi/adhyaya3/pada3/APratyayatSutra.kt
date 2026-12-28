package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.3.102 अ प्रत्ययात्: चिकीर्षा, जिहीर्षा, पुत्रीया, पुत्रकाम्या, लोलूया, कण्डूया. */
object APratyayatSutra : KrtAffixSutra(
    "3.3.102", "अ प्रत्ययात्",
    "प्रत्ययान्त धातु से स्त्रीलिङ्ग भाव में अ होता है।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("अ"),
) {
    override fun applies(it: KrtAsk) = it.sanadi != null

    override val takesSanadi get() = true
}
