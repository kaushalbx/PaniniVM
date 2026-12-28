package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.30 नाडीमुष्ट्योश्च: नाडिन्धम, नाडिन्धय, मुष्टिन्धम. */
object NadimushtyoshCaSutra : KrtAffixSutra(
    "3.2.30", "नाडीमुष्ट्योश्च",
    "नाडी और मुष्टि उपपद रहते ध्मा, धे से खश् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खश्"), bars = setOf("3.2.3"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("नाडी", "मुष्टि") && it.root("ध्मा", "धे")
}
