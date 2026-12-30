package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.101 अवद्यपण्यवर्या गर्ह्यपणितव्यानिरोधेषु: अवद्यं पापम्, पण्यः कम्बलः, शतेन वर्या कन्या; otherwise अनुद्यम्, पाण्यम्, वृत्यम्. */
object AvadyapanyavaryaSutra : KrtAffixSutra(
    "3.1.101", "अवद्यपण्यवर्या गर्ह्यपणितव्यानिरोधेषु",
    "निन्द्य, व्यवहार्य और अनिरोध अर्थ में क्रमशः अवद्य, पण्य, वर्य निपातित हैं।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("यत्"),
) {
    override fun applies(it: KrtAsk) = word(it) != null
    private fun word(it: KrtAsk) = when {
        it.says(DerivationalEnvironment.GARHYA) && it.root("वद्") && it.up("नञ्") -> "अवद्य"
        it.says(DerivationalEnvironment.PANITAVYA) && it.root("पण्") -> "पण्य"
        it.says(DerivationalEnvironment.ANIRODHA) && it.id == "09.0045" -> "वर्य"
        else -> null
    }

    override fun readyForms(ask: KrtAsk) = listOfNotNull(word(ask))
}
