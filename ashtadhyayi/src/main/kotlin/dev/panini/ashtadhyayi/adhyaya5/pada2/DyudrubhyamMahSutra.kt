package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.108 द्युद्रुभ्यां मः: द्युम, द्रुम, fixed words, so मतुप् is no option. */
object DyudrubhyamMahSutra : TaddhitaAffixSutra(
    "5.2.108", "द्युद्रुभ्यां मः",
    "द्यु और द्रु से मत्वर्थ में म होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("म"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("द्यु", "द्रु")
}
