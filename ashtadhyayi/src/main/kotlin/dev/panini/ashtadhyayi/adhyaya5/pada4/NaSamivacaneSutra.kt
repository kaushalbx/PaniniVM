package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.5 न सामिवचने: सामिकृत, अर्धकृत. */
object NaSamivacaneSutra : TaddhitaNishedhaSutra(
    "5.4.5", "न सामिवचने",
    "सूत्र में कहे शब्दों से पूर्व सूत्र का प्रत्यय या लुक् नहीं होता।",
    setOf(DerivationalMeaning.ANATYANTA_GATI), setOf("5.4.4"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.SAMI_VACANA)
}
