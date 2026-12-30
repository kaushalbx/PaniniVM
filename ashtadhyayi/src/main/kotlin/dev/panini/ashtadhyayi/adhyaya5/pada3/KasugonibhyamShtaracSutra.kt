package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.90 कासूगोणीभ्यां ष्टरच्: कासूतर, गोणीतर. */
object KasugonibhyamShtaracSutra : TaddhitaAffixSutra(
    "5.3.90", "कासूगोणीभ्यां ष्टरच्",
    "कासू, गोणी से सूत्र के अर्थ में ष्टरच् होता है।",
    setOf(DerivationalMeaning.HRASVA), listOf("ष्टरच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कासू", "गोणी")
}
