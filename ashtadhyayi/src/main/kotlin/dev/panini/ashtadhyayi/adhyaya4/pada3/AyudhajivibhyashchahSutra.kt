package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.91 आयुधजीविभ्यश्छः पर्वते: हृद्गोलीय, अन्धकवर्तीय, रोहितगिरीय. */
object AyudhajivibhyashchahSutra : TaddhitaAffixSutra(
    "4.3.91", "आयुधजीविभ्यश्छः पर्वते",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में छ होता है।",
    setOf(DerivationalMeaning.ABHIJANA), listOf("छ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.AYUDHAJIVIN)
}
