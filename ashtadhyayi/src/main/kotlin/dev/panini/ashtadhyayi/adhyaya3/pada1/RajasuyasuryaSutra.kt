package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.114 राजसूयसूर्यमृषोद्यरुच्यकुप्यकृष्टपच्याव्यथ्याः:  */
object RajasuyasuryaSutra : KrtAffixSutra(
    "3.1.114", "राजसूयसूर्यमृषोद्यरुच्यकुप्यकृष्टपच्याव्यथ्याः",
    "राजसूय, सूर्य, मृषोद्य, रुच्य, कुप्य, कृष्टपच्य, अव्यथ्य क्यबन्त निपातित हैं।",
    senses = setOf(DerivationalMeaning.KRTYA, DerivationalMeaning.KARTR),
    affixes = listOf("क्यप्"), bars = setOf("3.1.106"),
) {
    override fun applies(it: KrtAsk) = word(it) != null
    private fun word(it: KrtAsk): String? = if (it.meaning == DerivationalMeaning.KARTR) when {
        it.root("सृ") && it.says(DerivationalEnvironment.DEVATA_KARTR) -> "सूर्य"
        it.root("रुच्") && !it.nic && it.pres.isEmpty() && it.upapada == null && it.affix == "क्यप्" -> "रुच्य"
        it.root("व्यथ्") && it.up("नञ्") -> "अव्यथ्य"
        it.root("पच्") && it.up("कृष्ट") -> "कृष्टपच्य"
        else -> null
    } else when {
        it.root("सु") && it.up("राजन्") -> "राजसूय"
        it.root("वद्") && it.up("मृषा") -> "मृषोद्य"
        it.root("गुप्") && it.says(DerivationalEnvironment.SAMJNA) -> "कुप्य"
        else -> null
    }

    override fun readyForms(ask: KrtAsk) = listOfNotNull(word(ask))
}
