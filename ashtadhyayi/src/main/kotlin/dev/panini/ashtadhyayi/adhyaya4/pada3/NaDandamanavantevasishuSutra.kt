package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.130 न दण्डमाणवान्तेवासिषु: गौकक्ष, दाक्ष. */
object NaDandamanavantevasishuSutra : TaddhitaNishedhaSutra(
    "4.3.130", "न दण्डमाणवान्तेवासिषु",
    "सूत्र में कहे शब्दों से पूर्व सूत्र का प्रत्यय या लुक् नहीं होता।",
    setOf(DerivationalMeaning.TASYEDAM), setOf("4.3.126"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.DANDAMANAVA)
}
