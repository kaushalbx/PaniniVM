package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.165 जम्ब्वा वा: जाम्बव, जम्बु, जम्बू. */
object JambvaVaSutra : TaddhitaAffixSutra(
    "4.3.165", "जम्ब्वा वा",
    "जम्बू से सूत्र के अर्थ में अण् विकल्प से होता है।",
    setOf(DerivationalMeaning.PHALA), listOf("अण्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("जम्बू")
}
