package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.10 प्रयै रोहिष्यै अव्यथिष्यै: प्रयै देवेभ्यः, अपामोषधीनां रोहिष्यै, अव्यथिष्यै. */
object PrayaiRohishyaiSutra : KrtAffixSutra(
    "3.4.10", "प्रयै रोहिष्यै अव्यथिष्यै",
    "वेद में प्रयै, रोहिष्यै, अव्यथिष्यै निपातित हैं।",
    senses = setOf(DerivationalMeaning.TUMARTHA),
    affixes = listOf("कै"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.CHANDAS) && word(it) != null
    private fun word(it: KrtAsk) = when {
        it.affix != null -> null
        it.root("या") && it.pre == "प्र" -> "प्रयै"
        it.root("रुह्") && it.pres.isEmpty() -> "रोहिष्यै"
        it.root("व्यथ्") && it.up("नञ्") -> "अव्यथिष्यै"
        else -> null
    }

    override fun readyForms(ask: KrtAsk) = listOfNotNull(word(ask))
}
