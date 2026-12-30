package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.18 अलंखल्वोः प्रतिषेधयोः प्राचां क्त्वा: अलं कृत्वा, खलु कृत्वा; for others अलं रोदनेन. */
object AlamkhalvohSutra : KrtAffixSutra(
    "3.4.18", "अलंखल्वोः प्रतिषेधयोः प्राचां क्त्वा",
    "निषेधार्थक अलम् और खलु के योग में प्राचीनों के मत से क्त्वा होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("क्त्वा"),
) {
    override fun applies(it: KrtAsk) = it.up("अलम्", "खलु")
}
