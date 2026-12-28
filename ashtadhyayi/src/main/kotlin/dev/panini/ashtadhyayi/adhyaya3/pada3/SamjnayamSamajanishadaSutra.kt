package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.99 संज्ञायां समजनिषदनिपतमनविदषुञ्शीङ्भृञिणः: समज्या, निषद्या, निपत्या. */
object SamjnayamSamajanishadaSutra : KrtAffixSutra(
    "3.3.99", "संज्ञायां समजनिषदनिपतमनविदषुञ्शीङ्भृञिणः",
    "संज्ञा में सम्-अज्, नि-सद्, नि-पत्, मन्, विद्, सु, शी, भृ, इण् से क्यप् होता है।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("क्यप्"), bars = setOf("3.3.103"),
) {
    override fun applies(it: KrtAsk) = it.says(SAMJNA) && (it.pre == "सम्" && it.root("अज्") || it.pre == "नि" && it.root("सद्") || it.pre == "नि" && it.root("पत्") || it.pres.isEmpty() && it.root("मन्") || it.pres.isEmpty() && it.root("विद्") || it.pres.isEmpty() && it.root("सु") || it.pres.isEmpty() && it.root("शी") || it.pres.isEmpty() && it.root("भृ") || it.pres.isEmpty() && it.root("इ"))
}
