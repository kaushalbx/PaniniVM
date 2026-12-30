package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.56 देवमनुष्यपुरुषपुरुमर्त्येभ्यो द्वितीयासप्तम्योर्बहुलम्: देवत्रा, मनुष्यत्रा, पुरुषत्रा, पुरुत्रा, मर्त्यत्रा. */
object DevamanushyapurushapurumartyebhyoSutra : TaddhitaAffixSutra(
    "5.4.56", "देवमनुष्यपुरुषपुरुमर्त्येभ्यो द्वितीयासप्तम्योर्बहुलम्",
    "देव, मनुष्य, पुरुष, पुरु से सूत्र के अर्थ में त्रा होता है।",
    setOf(DerivationalMeaning.DVITIYA_SAPTAMI), listOf("त्रा"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("देव", "मनुष्य", "पुरुष", "पुरु", "मर्त्य")
}
