package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.102 तित्तिरिवरतन्तुखण्डिकोखाच्छण्: तैत्तिरीय, वारतन्तवीय, खाण्डिकीय, औखीय. Of the Veda only; a verse taught by तित्तिरि is not so called. */
object TittirivaratantukhandikokhacChanSutra : TaddhitaAffixSutra(
    "4.3.102", "तित्तिरिवरतन्तुखण्डिकोखाच्छण्",
    "तित्तिरि आदि से वेद-प्रवचन में छण् होता है।",
    setOf(DerivationalMeaning.PROKTA), listOf("छण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("तित्तिरि", "वरतन्तु", "खण्डिक", "उख") && state.says(DerivationalEnvironment.CHANDAS)
}
