package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.124 जालमानायः: आनाय. */
object JalamAnayahSutra : KrtAffixSutra(
    "3.3.124", "जालमानायः",
    "जाल अर्थ में आनाय निपातन है।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA),
    affixes = listOf("घञ्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "आङ्" && it.root("नी") && it.says(JALA)
}
