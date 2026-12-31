package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/**
 * 3.2.135 तृन्: कर्तृ, वदितृ.
 *
 * Vārttikas: `NayatehShukCaVartika`, `TrnvidhavRtvikshuVartika`, `TvisherDevatayamVartika`.
 */
object TrnSutra : KrtAffixSutra(
    "3.2.135", "तृन्",
    "शील, धर्म, साधुकारिता वाले कर्ता में सब धातुओं से तृन् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("तृन्"), general = true,
) {
    override fun applies(it: KrtAsk) = it.upapada == null
}
