package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.89 छन्दसि परिपन्थिपरिपरिणौ पर्यवस्थातरि: परिपन्थिन्, परिपरिन्. */
object ChandasiParipanthipariparinauSutra : TaddhitaAffixSutra(
    "5.2.89", "छन्दसि परिपन्थिपरिपरिणौ पर्यवस्थातरि",
    "परिपन्थ, परिपर से सूत्र के अर्थ में इनि होता है।",
    setOf(DerivationalMeaning.PARYAVASTHATR), listOf("इनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("परिपन्थ", "परिपर") && state.says(DerivationalEnvironment.CHANDAS)
}
