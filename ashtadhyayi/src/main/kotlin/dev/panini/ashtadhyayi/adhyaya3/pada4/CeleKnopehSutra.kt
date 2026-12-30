package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.33 चेले क्नोपेः: चेलक्नोपं वृष्टो देवः, वस्त्रक्नोपम्, वसनक्नोपम्. */
object CeleKnopehSutra : KrtAffixSutra(
    "3.4.33", "चेले क्नोपेः",
    "चेल अर्थ वाला कर्म उपपद रहते क्नोपि से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.nic && it.root("क्नूय्") && it.up("चेल", "वस्त्र", "वसन")
}
