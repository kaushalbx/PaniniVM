package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 3.3.2 भूतेऽपि दृश्यन्ते: the uṇādi affixes also of what has been: वृत्तमिदं वर्त्म, चरितं तदिति चर्म, भसितं तदिति भस्म. The three have मनिन् (Uṇādi 4.144); for any
 * other root the speaker states that the word has it, since दृश्यन्ते leaves it to usage.
 */
object BhuteApiDrshyanteSutra : KrtAffixSutra(
    "3.3.2", "भूतेऽपि दृश्यन्ते",
    "भूत अर्थ में भी उणादि प्रत्यय देखे जाते हैं।",
    senses = setOf(DerivationalMeaning.UNADI_BHUTA),
    affixes = listOf("मनिँन्"),
) {
    override fun applies(it: KrtAsk) = it.affix == "मनिँन्" || it.pres.isEmpty() && it.upapada == null && it.root("वृत्", "चर्", "भस्")
}
