package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.80 व्रते: स्थण्डिलशायिन्, अश्राद्धभोजिन्. */
object VrateSutra : KrtAffixSutra(
    "3.2.80", "व्रते",
    "व्रत का बोध होने पर सुबन्त उपपद रहते णिनि होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("णिनिँ"), bars = setOf("3.2.15"),
) {
    override fun applies(it: KrtAsk) = it.upapada != null && it.says(VRATA) && !it.up("वाच्")
}
