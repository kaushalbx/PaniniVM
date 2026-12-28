package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.78 सुप्यजातौ णिनिस्ताच्छील्ये: उष्णभोजिन्, शीतभोजिन्. */
object SupyajatauNinisSutra : KrtAffixSutra(
    "3.2.78", "सुप्यजातौ णिनिस्ताच्छील्ये",
    "जाति से भिन्न सुबन्त उपपद रहते शील अर्थ में णिनि होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("णिनिँ"),
) {
    override fun applies(it: KrtAsk) = it.upapada != null && !it.up("अलम्") && !it.says(JATI)
}
