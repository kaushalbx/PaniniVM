package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.99 गोत्रक्षत्रियाख्येभ्यो बहुलं वुञ्: ग्लौचुकायनक, औपगवक, नाकुलक, साहदेवक, पाणिनीय. */
object GotrakshatriyakhyebhyoSutra : TaddhitaAffixSutra(
    "4.3.99", "गोत्रक्षत्रियाख्येभ्यो बहुलं वुञ्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में वुञ् होता है।",
    setOf(DerivationalMeaning.BHAKTI), listOf("वुञ्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = (state.says(DerivationalEnvironment.GOTRA) || state.says(DerivationalEnvironment.KSHATRIYA)) && !stem.isIn("पाणिन", "पौरव")
}
