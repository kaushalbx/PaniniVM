package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.14 ऋषभोपानहोर्ञ्यः: आर्षभ्य, औपानह्य. */
object RshabhopanahornyahSutra : TaddhitaAffixSutra(
    "5.1.14", "ऋषभोपानहोर्ञ्यः",
    "ऋषभ, उपानह् से प्रकृत अर्थ में ञ्य होता है।",
    setOf(DerivationalMeaning.TADARTHA), listOf("ञ्य"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ऋषभ", "उपानह्")
}
