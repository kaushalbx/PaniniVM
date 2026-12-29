package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.78 खः सर्वधुरात्: सर्वधुरीण. */
object KhahSarvadhuratSutra : TaddhitaAffixSutra(
    "4.4.78", "खः सर्वधुरात्",
    "सर्वधुरा से प्रकृत अर्थ में ख होता है।",
    setOf(DerivationalMeaning.VAHATI), listOf("ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सर्वधुरा")
}
