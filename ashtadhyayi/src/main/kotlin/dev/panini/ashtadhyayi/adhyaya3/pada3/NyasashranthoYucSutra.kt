package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/**
 * 3.3.107 ण्यासश्रन्थो युच्: कारणा, हारणा, आसना.
 *
 * Vārttikas: `GhattiVandiVidibhyahVartika`, `IsherAnicchartasyaVartika`.
 */
object NyasashranthoYucSutra : KrtAffixSutra(
    "3.3.107", "ण्यासश्रन्थो युच्",
    "ण्यन्त, आस्, श्रन्थ् से स्त्रीलिङ्ग में युच् होता है।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("युच्"), bars = setOf("3.3.103"),
) {
    override fun applies(it: KrtAsk) = it.nic || it.root("आस्", "श्रन्थ्")
}
