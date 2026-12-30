package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.68 भव्यगेयप्रवचनीयोपस्थानीयजन्याप्लाव्यापात्या वा: भव्यो माणवकः, गेयो माणवकः साम्नाम्, प्रवचनीयो गुरुः स्वाध्यायस्य. The affix is stated, for the doer has ण्वुल् and तृच् too. */
object BhavyageyapravacaniyaSutra : KrtAffixSutra(
    "3.4.68", "भव्यगेयप्रवचनीयोपस्थानीयजन्याप्लाव्यापात्या वा",
    "भव्य, गेय, प्रवचनीय, उपस्थानीय, जन्य, आप्लाव्य, आपात्य कर्ता में भी होते हैं।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("यत्", "ण्यत्", "अनीयर्"), bars = setOf("3.3.113"),
) {
    override fun applies(it: KrtAsk) = it.affix != null && it.affix == affix(it)
    private fun affix(it: KrtAsk) = when {
        it.pres.isEmpty() && it.root("भू", "गै", "जन्") -> "यत्"
        it.pre == "प्र" && it.id == "02.0058" || it.pre == "उप" && it.root("स्था") -> "अनीयर्"
        it.pre == "आङ्" && it.root("प्लु", "पत्") -> "ण्यत्"
        else -> null
    }

    override fun affixesFor(ask: KrtAsk) = listOfNotNull(affix(ask))
}
