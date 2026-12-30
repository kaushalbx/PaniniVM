package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.136 आतश्चोपसर्गे: प्रस्थः, सुग्लः, सुम्लः. */
object AtashCopasargeKahSutra : KrtAffixSutra(
    "3.1.136", "आतश्चोपसर्गे",
    "उपसर्ग रहते आकारान्त धातु से क होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("क"),
) {
    override fun applies(it: KrtAsk) = it.upapada == null && it.pres.isNotEmpty() && it.endsInA && !it.root("श्यै", "पा", "घ्रा", "ध्मा", "धे")
}
