package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.119 पदास्वैरिबाह्यापक्ष्येषु च: प्रगृह्यं पदम्, गृह्यका इमे, ग्रामगृह्या सेना, अर्जुनगृह्याः. */
object PadasvairibahyaSutra : KrtAffixSutra(
    "3.1.119", "पदास्वैरिबाह्यापक्ष्येषु च",
    "पद, परतन्त्र, बाह्य और पक्ष्य अर्थ में ग्रह् से क्यप् होता है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("क्यप्"),
) {
    override fun applies(it: KrtAsk) = it.root("ग्रह्") && !it.nic && it.says(DerivationalEnvironment.PADA_ASVAIRIN)
}
