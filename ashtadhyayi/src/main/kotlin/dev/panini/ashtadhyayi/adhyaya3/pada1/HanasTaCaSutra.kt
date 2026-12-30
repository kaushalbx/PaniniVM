package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.108 हनस्त च: ब्रह्महत्या, अश्वहत्या. The word is seen in the feminine only. */
object HanasTaCaSutra : KrtAffixSutra(
    "3.1.108", "हनस्त च",
    "सुबन्त उपपद रहते हन् से भाव में क्यप् होता है और न् को त्; यह शब्द स्त्रीलिङ्ग में ही दिखता है।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("क्यप्"),
) {
    override fun applies(it: KrtAsk) = it.root("हन्") && it.upapada != null && it.pres.isEmpty()
    override fun rootForm(ask: KrtAsk) = "हत्"
}
