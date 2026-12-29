package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.128 चटकाया ऐरक्: चाटकैर; by the vārttika also after चटक. */
object CatakayaAirakSutra : TaddhitaAffixSutra(
    "4.1.128", "चटकाया ऐरक्",
    "चटका से अपत्य में ऐरक् होता है; वार्तिक से चटक से भी।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ऐरक्"), blocks = setOf("4.1.120", "4.1.95"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("चटका", "चटक")
}
