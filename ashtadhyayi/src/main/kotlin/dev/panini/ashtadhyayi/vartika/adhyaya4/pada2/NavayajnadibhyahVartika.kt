package dev.panini.ashtadhyayi.vartika.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.2.35: नावयज्ञिक, पाकयज्ञिक, the time in which that rite is held. */
object NavayajnadibhyahVartika : TaddhitaAffixSutra(
    "vartika:4.2.35:navayajnadi", "ठञ्प्रकरणे तदस्मिन् वर्तत इति नवयज्ञादिभ्य उपसंख्यानम्",
    "नवयज्ञ आदि से वह इसमें होता है अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.ASMIN_VARTATE), listOf("ठञ्"), ungoverned = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("नवयज्ञ", "पाकयज्ञ")
}
