package dev.panini.ashtadhyayi.vartika.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.3.107: अध्येषणा, अन्वेषणा, पर्येषणा. */
object IsherAnicchartasyaVartika : KrtAffixSutra(
    "vartika:3.3.107:isher-anicchartasya", "इषेरनिच्छार्थस्य युज्वक्तव्यः",
    "इच्छा से भिन्न अर्थ वाले इष् से स्त्रीलिङ्ग में युच् होता है।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("युच्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.root("इष्") && it.pre in setOf("अधि", "अनु", "परि")
}
