package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.64 छेदादिभ्यो नित्यम्: छैदिक, भैदिक. */
object ChedadibhyoNityamSutra : TaddhitaAffixSutra(
    "5.1.64", "छेदादिभ्यो नित्यम्",
    "छेद, भेद, द्रोह, दोह आदि से प्रकृत अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.ARHATI), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("छेद", "भेद", "द्रोह", "दोह", "कर्ष", "विकर्ष", "प्रकर्ष", "विप्रकर्ष", "सम्प्रयोग", "विप्रयोग", "सम्प्रश्न", "विप्रश्न")
}
