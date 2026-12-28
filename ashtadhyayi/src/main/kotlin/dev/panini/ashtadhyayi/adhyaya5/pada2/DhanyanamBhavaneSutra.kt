package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.1 धान्यानां भवने क्षेत्रे खञ्: मौद्गीन, कौद्रवीण, कौलत्थीन. */
object DhanyanamBhavaneSutra : TaddhitaAffixSutra(
    "5.2.1", "धान्यानां भवने क्षेत्रे खञ्",
    "धान्यवाची से उसका उत्पत्ति-क्षेत्र अर्थ में खञ् होता है।",
    setOf(DerivationalMeaning.BHAVANA_KSHETRA), listOf("खञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.DHANYA)
}
