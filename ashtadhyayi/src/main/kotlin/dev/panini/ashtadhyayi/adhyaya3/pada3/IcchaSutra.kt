package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/**
 * 3.3.101 इच्छा: इच्छा.
 *
 * Vārttikas: `JagarterAkaroVaVartika`, `ParicaryadinamVartika`.
 */
object IcchaSutra : KrtAffixSutra(
    "3.3.101", "इच्छा",
    "इष् से श और यक् का अभाव निपातन से: इच्छा।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("श"),
) {
    override fun applies(it: KrtAsk) = it.root("इष्")

    override fun rootForm(ask: KrtAsk): String? = "इच्छ्"
}
