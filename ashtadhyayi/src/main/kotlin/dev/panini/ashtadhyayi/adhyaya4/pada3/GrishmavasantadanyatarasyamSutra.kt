package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.46 ग्रीष्मवसन्तादन्यतरस्याम्: वासन्तक, वासन्त. */
object GrishmavasantadanyatarasyamSutra : TaddhitaAffixSutra(
    "4.3.46", "ग्रीष्मवसन्तादन्यतरस्याम्",
    "ग्रीष्म, वसन्त से उस काल में बोये गये के अर्थ में वुञ् विकल्प से होता है।",
    setOf(DerivationalMeaning.UPTA), listOf("वुञ्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ग्रीष्म", "वसन्त")
}
