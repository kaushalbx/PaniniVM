package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.6 यथामुखसंमुखस्य दर्शनः खः: यथामुखीन, संमुखीन. */
object YathamukhasammukhasyaSutra : TaddhitaAffixSutra(
    "5.2.6", "यथामुखसंमुखस्य दर्शनः खः",
    "यथामुख और संमुख से दर्पण के अर्थ में ख होता है।",
    setOf(DerivationalMeaning.DARSHANA), listOf("ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("यथामुख", "संमुख", "सम्मुख")
}
