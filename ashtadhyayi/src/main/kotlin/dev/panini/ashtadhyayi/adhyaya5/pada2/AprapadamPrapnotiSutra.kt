package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.8 आप्रपदं प्राप्नोति: आप्रपदीन, a cloth that reaches the toes. */
object AprapadamPrapnotiSutra : TaddhitaAffixSutra(
    "5.2.8", "आप्रपदं प्राप्नोति",
    "आप्रपद से पहुँचने के अर्थ में ख होता है।",
    setOf(DerivationalMeaning.PRAPNOTI), listOf("ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("आप्रपद")
}
