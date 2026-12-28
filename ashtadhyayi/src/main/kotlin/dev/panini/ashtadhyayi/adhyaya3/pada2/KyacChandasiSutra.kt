package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.170 क्याच्छन्दसि: मित्रयु, सुम्नयु. */
object KyacChandasiSutra : KrtAffixSutra(
    "3.2.170", "क्याच्छन्दसि",
    "छन्द में क्य-प्रत्ययान्त से शील अर्थ में उ होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("उ"),
) {
    override fun applies(it: KrtAsk) = it.sanadi in setOf("क्यच्", "क्यङ्") && it.says(CHANDAS)

    override val takesSanadi get() = true
}
