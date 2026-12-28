package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.128 पूङ्यजोः शानन्: पवमान, यजमान. */
object PungyajohShananSutra : KrtAffixSutra(
    "3.2.128", "पूङ्यजोः शानन्",
    "पूङ् और यज् से शानन् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("शानन्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.upapada == null && (it.upadesha == "पूङ्" || it.root("यज्")) && it.says(VARTAMANA)
}
