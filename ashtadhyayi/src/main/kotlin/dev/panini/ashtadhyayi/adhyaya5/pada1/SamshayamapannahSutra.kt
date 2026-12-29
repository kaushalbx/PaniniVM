package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.73 संशयमापन्नः: सांशयिक. */
object SamshayamapannahSutra : TaddhitaAffixSutra(
    "5.1.73", "संशयमापन्नः",
    "संशय से उसे प्राप्त के अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.APANNA), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("संशय")
}
