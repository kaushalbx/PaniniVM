package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.37 परिन्योर्नीणोर्द्यूताभ्रेषयोः: परिणाय, न्याय. */
object ParinyorNinohSutra : KrtAffixSutra(
    "3.3.37", "परिन्योर्नीणोर्द्यूताभ्रेषयोः",
    "द्यूत में परि-नी से और उचित आचरण में नि-इण् से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"), bars = setOf("3.3.56"),
) {
    override fun applies(it: KrtAsk) = it.pre == "परि" && it.root("नी") && it.says(DYUTA) || it.pre == "नि" && it.root("इ") && it.says(ABHRESHA)
}
