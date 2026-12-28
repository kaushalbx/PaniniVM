package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.42 सर्वकूलाभ्रकरीषेषु कषः: सर्वङ्कष, कूलङ्कष, अभ्रङ्कष. */
object SarvakulabhrakarisheshuKashahSutra : KrtAffixSutra(
    "3.2.42", "सर्वकूलाभ्रकरीषेषु कषः",
    "सर्व, कूल, अभ्र, करीष उपपद रहते कष् से खच् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खच्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("सर्व", "कूल", "अभ्र", "करीष") && it.root("कष्")
}
