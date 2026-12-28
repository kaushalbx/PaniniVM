package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.15 अधिकरणे शेतेः: खशय, गर्तशय. */
object AdhikaraneShetehSutra : KrtAffixSutra(
    "3.2.15", "अधिकरणे शेतेः",
    "अधिकरण उपपद रहते शी से अच् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("अच्"),
) {
    override fun applies(it: KrtAsk) = it.adhikarana && it.root("शी")
}
