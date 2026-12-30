package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.123 छन्दसि निष्टर्क्यदेवहूयप्रणीयोन्नीयोच्छिष्यमर्यस्तर्याध्वर्यखन्यखान्यदेवयज्यापृच्छ्यप्रतिषीव्यब्रह्मवाद्यभाव्यस्ताव्योपचाय्यपृडानि:  */
object ChandasiNishtarkyaSutra : KrtAffixSutra(
    "3.1.123", "छन्दसि निष्टर्क्यदेवहूयप्रणीयोन्नीयोच्छिष्यमर्यस्तर्याध्वर्यखन्यखान्यदेवयज्यापृच्छ्यप्रतिषीव्यब्रह्मवाद्यभाव्यस्ताव्योपचाय्यपृडानि",
    "वेद में निष्टर्क्य आदि शब्द निपातित हैं।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("क्यप्"), bars = setOf("3.1.106", "3.1.109", "3.1.110", "3.1.111"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.CHANDAS) && words(it).isNotEmpty()
    private fun words(it: KrtAsk): List<String> = when {
        it.root("कृत्") && it.pre in setOf("निस्", "निर्") -> listOf("निष्टर्क्य")
        it.root("ह्वे", "हु") && it.up("देव") -> listOf("देवहूय")
        it.root("नी") && it.pre == "प्र" -> listOf("प्रणीय")
        it.root("नी") && it.pre == "उद्" -> listOf("उन्नीय")
        it.root("शिष्") && it.pre == "उद्" -> listOf("उच्छिष्य")
        it.root("मृ") && it.pres.isEmpty() -> listOf("मर्य")
        it.root("स्तृ") && it.pres.isEmpty() -> listOf("स्तर्या")
        it.root("ध्वृ") && it.pres.isEmpty() -> listOf("ध्वर्य")
        it.root("खन्") && it.pres.isEmpty() -> listOf("खन्य", "खान्य")
        it.root("यज्") && it.up("देव") -> listOf("देवयज्या")
        it.root("प्रच्छ्") && it.pre == "आङ्" -> listOf("आपृच्छ्य")
        it.root("सिव्") && it.pre == "प्रति" -> listOf("प्रतिषीव्य")
        it.root("वद्") && it.up("ब्रह्मन्") -> listOf("ब्रह्मवाद्य")
        it.root("भू") && it.pres.isEmpty() && it.upapada == null -> listOf("भाव्य")
        it.root("स्तु") && it.pres.isEmpty() -> listOf("स्ताव्य")
        it.root("चि") && it.pre == "उप" && !it.says(DerivationalEnvironment.AGNI_AKHYA) -> listOf("उपचाय्य")
        else -> emptyList()
    }

    override fun readyForms(ask: KrtAsk) = words(ask)
}
