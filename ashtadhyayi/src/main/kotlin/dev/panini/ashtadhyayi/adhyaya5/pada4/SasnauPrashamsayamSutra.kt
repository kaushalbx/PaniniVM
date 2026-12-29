package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.40 सस्नौ प्रशंसायाम्: मृत्सा, मृत्स्ना. */
object SasnauPrashamsayamSutra : TaddhitaAffixSutra(
    "5.4.40", "सस्नौ प्रशंसायाम्",
    "मृद् से प्रशंसा में स और स्न होते हैं।",
    setOf(DerivationalMeaning.PRASHASTA), listOf("स", "स्न"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मृद्")
}
