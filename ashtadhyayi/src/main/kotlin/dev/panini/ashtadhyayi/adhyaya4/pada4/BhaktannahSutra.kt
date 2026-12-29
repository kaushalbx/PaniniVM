package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.100 भक्ताण्णः: भाक्त. */
object BhaktannahSutra : TaddhitaAffixSutra(
    "4.4.100", "भक्ताण्णः",
    "भक्त से प्रकृत अर्थ में ण होता है।",
    setOf(DerivationalMeaning.TATRA_SADHU), listOf("ण"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("भक्त")
}
