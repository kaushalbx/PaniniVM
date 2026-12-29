package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.34 शब्ददर्दुरं करोति: शाब्दिक, दार्दुरिक. */
object ShabdadarduramKarotiSutra : TaddhitaAffixSutra(
    "4.4.34", "शब्ददर्दुरं करोति",
    "शब्द, दर्दुर से उसे करने वाले के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.KAROTI), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शब्द", "दर्दुर")
}
