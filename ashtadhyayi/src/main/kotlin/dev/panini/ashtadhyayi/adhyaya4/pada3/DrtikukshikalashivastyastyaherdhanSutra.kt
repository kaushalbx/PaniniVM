package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.56 दृतिकुक्षिकलशिवस्त्यस्त्यहेर्ढञ्: दार्तेय, कौक्षेय, कालशेय, वास्तेय, आहेय. */
object DrtikukshikalashivastyastyaherdhanSutra : TaddhitaAffixSutra(
    "4.3.56", "दृतिकुक्षिकलशिवस्त्यस्त्यहेर्ढञ्",
    "दृति, कुक्षि, कलशि, वस्ति आदि से प्रकृत अर्थ में ढञ् होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("ढञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("दृति", "कुक्षि", "कलशि", "वस्ति", "अस्ति", "अहि")
}
