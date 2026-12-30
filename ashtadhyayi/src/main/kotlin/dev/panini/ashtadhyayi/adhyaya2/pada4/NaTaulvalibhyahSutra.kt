package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.61 न तौल्वलिभ्यः: not after तौल्वलि and its like, eastern though they are: तौल्वलायन. */
object NaTaulvalibhyahSutra : TaddhitaNishedhaSutra(
    "2.4.61", "न तौल्वलिभ्यः",
    "तौल्वलि आदि से युव-प्रत्यय का लुक् नहीं होता।",
    setOf(DerivationalMeaning.YUVAN_APATYA), setOf("2.4.60"),
) {
    internal fun teaches(stem: DerivationTerm) = stem.inGana(27)

    override fun applies(stem: DerivationTerm, state: DerivationState) = teaches(stem) && state.says(DerivationalEnvironment.PRACYA_GOTRA)
}
