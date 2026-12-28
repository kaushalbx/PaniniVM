package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.89 सुकर्मपापमन्त्रपुण्येषु कृञः: सुकृत्, कर्मकृत्, पापकृत्. */
object SukarmapapamantraKrnahSutra : KrtAffixSutra(
    "3.2.89", "सुकर्मपापमन्त्रपुण्येषु कृञः",
    "भूत में सु, कर्मन्, पाप, मन्त्र, पुण्य उपपद रहते कृ से क्विप् होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("क्विप्"),
) {
    override fun applies(it: KrtAsk) = it.root("कृ") && (it.up("कर्मन्", "पाप", "मन्त्र", "पुण्य") || it.pre == "सु")
}
