package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.29 विभाषा परावराभ्याम्: परतः, परस्तात्. */
object VibhashaParavarabhyamSutra : TaddhitaAffixSutra(
    "5.3.29", "विभाषा परावराभ्याम्",
    "पर, अवर से सूत्र के अर्थ में अतसुच् विकल्प से होता है।",
    setOf(DerivationalMeaning.DIGDESHAKALA), listOf("अतसुँच्"), vibhasha = true, blocks = setOf("5.3.27"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पर", "अवर")
}
