package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.138 अनुपसर्गाल्लिम्पविन्दधारिपारिवेद्युदेजिचेतिसातिसाहिभ्यश्च: लिम्पः, विन्दः, धारयः, पारयः, वेदयः, उदेजयः, चेतयः, साहयः; by the vārttika निलिम्पा नाम देवाः. */
object AnupasargallimpavindaSutra : KrtAffixSutra(
    "3.1.138", "अनुपसर्गाल्लिम्पविन्दधारिपारिवेद्युदेजिचेतिसातिसाहिभ्यश्च",
    "उपसर्गरहित लिम्प्, विन्द्, धारि, पारि, वेदि, उदेजि, चेति, साति, साहि से श होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("श"),
) {
    override fun applies(it: KrtAsk) = it.upapada == null && if (it.nic) it.root("एज्") && it.pre == "उद्" || it.pres.isEmpty() && it.root("धृ", "पृ", "पार्", "विद्", "चित्", "सह्") else it.root("लिप्") && (it.pres.isEmpty() || it.pre == "नि") || it.id == "06.0168" && it.pres.isEmpty()
}
