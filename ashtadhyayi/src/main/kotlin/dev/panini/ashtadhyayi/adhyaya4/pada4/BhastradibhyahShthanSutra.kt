package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.16 भस्त्रादिभ्यः ष्ठन्: भस्त्रिक, भरटिक. */
object BhastradibhyahShthanSutra : TaddhitaAffixSutra(
    "4.4.16", "भस्त्रादिभ्यः ष्ठन्",
    "भस्त्रा, भरट, भरण, शीर्षभार आदि से उससे ले जाने वाले के अर्थ में ष्ठन् होता है।",
    setOf(DerivationalMeaning.HARATI), listOf("ष्ठन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("भस्त्रा", "भरट", "भरण", "शीर्षभार", "अंसभार", "अंसेभार")
}
