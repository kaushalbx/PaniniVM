package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.29 नासिकास्तनयोर्ध्माधेटोः: स्तनन्धय, नासिकन्धम, नासिकन्धय. */
object NasikastanayorDhmadhetohSutra : KrtAffixSutra(
    "3.2.29", "नासिकास्तनयोर्ध्माधेटोः",
    "नासिका और स्तन उपपद रहते ध्मा, धे से खश् होता है; स्तन रहते धे से ही।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खश्"), bars = setOf("3.2.3"),
) {
    override fun applies(it: KrtAsk) = it.karman && (it.up("स्तन") && it.root("धे") || it.up("नासिका") && it.root("ध्मा", "धे"))
}
