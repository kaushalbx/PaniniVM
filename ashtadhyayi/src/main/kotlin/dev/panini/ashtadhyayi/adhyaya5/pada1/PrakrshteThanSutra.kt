package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.108 प्रकृष्टे ठञ्: कालिक. */
object PrakrshteThanSutra : TaddhitaAffixSutra(
    "5.1.108", "प्रकृष्टे ठञ्",
    "काल से दीर्घ काल वाले के अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.PRAKRSHTA), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("काल")
}
