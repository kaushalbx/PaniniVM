package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.10 वयसि च: अस्थिहर, कवचहर. */
object VayasiCaSutra : KrtAffixSutra(
    "3.2.10", "वयसि च",
    "आयु का बोध होने पर हृ से अच् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("अच्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.root("हृ") && it.says(VAYAS)
}
