package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.135 होत्राभ्यश्छः: अच्छावाकीय, अच्छावाकत्व, मित्रावरुणीय, पोत्रीय. */
object HotrabhyashchahSutra : TaddhitaAffixSutra(
    "5.1.135", "होत्राभ्यश्छः",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में छ विकल्प से होता है।",
    setOf(DerivationalMeaning.TASYA_BHAVA), listOf("छ"), vibhasha = true, blocks = setOf("5.1.124", "5.1.129"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.HOTRA)
}
