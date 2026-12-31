package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/**
 * 3.2.38 प्रियवशे वदः खच्: प्रियंवद, वशंवद.
 *
 * Vārttikas: `DeCaVihayasoVihadeshahVartika`, `KhaccaDidVaVartika`, `VihayasoVihaCaVartika`.
 */
object PriyavasheVadahKhacSutra : KrtAffixSutra(
    "3.2.38", "प्रियवशे वदः खच्",
    "प्रिय और वश उपपद रहते वद् से खच् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खच्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("प्रिय", "वश") && it.root("वद्")
}
