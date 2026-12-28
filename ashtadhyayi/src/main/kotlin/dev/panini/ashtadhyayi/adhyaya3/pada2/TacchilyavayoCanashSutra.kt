package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.129 ताच्छील्यवयोवचनशक्तिषु चानश्: भूषयमाण (habit), वहमान (age), पचमान (being able). */
object TacchilyavayoCanashSutra : KrtAffixSutra(
    "3.2.129", "ताच्छील्यवयोवचनशक्तिषु चानश्",
    "शील, आयु और शक्ति अर्थ में चानश् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA, DerivationalMeaning.KARTR),
    affixes = listOf("चानश्"), bars = setOf("3.2.128"),
) {
    override fun applies(it: KrtAsk) = it.says(VARTAMANA) && it.upapada == null && (it.meaning == DerivationalMeaning.TACCHILYA || it.says(VAYAS) || it.says(SHAKTI))
}
