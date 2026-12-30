package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.31 चर्मोदरयोः पूरेः: चर्मपूरं स्तृणाति, उदरपूरं भुङ्क्ते. */
object CarmodarayohPurehSutra : KrtAffixSutra(
    "3.4.31", "चर्मोदरयोः पूरेः",
    "चर्म और उदर कर्म उपपद रहते पूरि से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.nic && it.root("पूर्") && it.up("चर्म", "चर्मन्", "उदर")
}
