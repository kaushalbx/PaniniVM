package dev.panini.ashtadhyayi.vartika.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.2.28: पैङ्गाक्षीपुत्रीय, तार्णबिन्दवीय. */
object PaingakshiputradibhyahVartika : TaddhitaAffixSutra(
    "vartika:4.2.28:paingakshiputradi", "छप्रकरणे पैङ्गाक्षीपुत्रादिभ्य उपसंख्यानम्",
    "पैङ्गाक्षीपुत्र आदि से वह इसका देवता है अर्थ में छ होता है।",
    setOf(DerivationalMeaning.DEVATA), listOf("छ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पैङ्गाक्षीपुत्र", "तार्णबिन्दव")
}
