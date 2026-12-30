package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.34 उपाधिभ्यां त्यकन्नासन्नारूढयोः: उपत्यक, अधित्यक. */
object UpadhibhyamTyakannasannarudhayohSutra : TaddhitaAffixSutra(
    "5.2.34", "उपाधिभ्यां त्यकन्नासन्नारूढयोः",
    "उप, अधि से सूत्र के अर्थ में त्यकन् होता है।",
    setOf(DerivationalMeaning.ASANNA_ARUDHA), listOf("त्यकन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("उप", "अधि")
}
