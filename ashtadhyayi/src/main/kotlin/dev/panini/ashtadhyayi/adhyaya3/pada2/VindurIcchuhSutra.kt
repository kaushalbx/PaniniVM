package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.169 विन्दुरिच्छुः: इच्छु. */
object VindurIcchuhSutra : KrtAffixSutra(
    "3.2.169", "विन्दुरिच्छुः",
    "विद् से विन्दु और इष् से इच्छु निपातन से होते हैं।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("उ"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("इष्") || it.root("विद्")

    override fun rootForm(ask: KrtAsk): String? = if (ask.root("इष्")) "इच्छ्" else "विन्द्"
}
