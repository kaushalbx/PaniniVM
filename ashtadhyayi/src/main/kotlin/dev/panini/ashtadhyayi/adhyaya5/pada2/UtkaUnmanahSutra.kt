package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.80 उत्क उन्मनाः: उत्क. */
object UtkaUnmanahSutra : TaddhitaAffixSutra(
    "5.2.80", "उत्क उन्मनाः",
    "उद् से उत्सुक के अर्थ में उत्क निपातित है।",
    setOf(DerivationalMeaning.UNMANAS), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("उद्", "उत्")
}
