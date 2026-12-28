package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.50 अपे क्लेशतमसोः: क्लेशापह, तमोऽपह. */
object ApeKleshatamasohSutra : KrtAffixSutra(
    "3.2.50", "अपे क्लेशतमसोः",
    "क्लेश और तमस् उपपद रहते अप-हन् से ड होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ड"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("क्लेश", "तमस्") && it.pre == "अप" && it.root("हन्")
}
