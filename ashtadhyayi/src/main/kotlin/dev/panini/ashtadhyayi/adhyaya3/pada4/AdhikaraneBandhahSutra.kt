package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.41 अधिकरणे बन्धः: चक्रबन्धं बद्धः, कूटबन्धम्, मुष्टिबन्धम्. */
object AdhikaraneBandhahSutra : KrtAffixSutra(
    "3.4.41", "अधिकरणे बन्धः",
    "अधिकरण उपपद रहते बन्ध् से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.adhikarana && it.root("बन्ध्")
}
