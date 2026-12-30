package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.16 भावलक्षणे स्थेण्कृञ्वदिचरिहुतमिजनिभ्यस्तोसुन्: आ संस्थातोः, पुरा सूर्यस्योदेतोः, अपाकर्तोः, प्रवदितोः, प्रचरितोः, होतोः, तमितोः, विजनितोः. */
object BhavalakshaneSthenSutra : KrtAffixSutra(
    "3.4.16", "भावलक्षणे स्थेण्कृञ्वदिचरिहुतमिजनिभ्यस्तोसुन्",
    "वेद में दूसरी क्रिया को लक्षित करने पर स्था, इ, कृ, वद्, चर्, हु, तम्, जन् से तोसुन् होता है।",
    senses = setOf(DerivationalMeaning.TUMARTHA),
    affixes = listOf("तोसुन्"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.CHANDAS) && it.says(DerivationalEnvironment.BHAVA_LAKSHANA) && (it.root("स्था", "कृ", "वद्", "चर्", "हु", "तम्", "जन्") || it.id == "02.0040")
}
