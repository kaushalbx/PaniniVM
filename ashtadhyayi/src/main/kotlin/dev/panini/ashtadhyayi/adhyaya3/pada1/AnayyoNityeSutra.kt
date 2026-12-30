package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.127 आनाय्योऽनित्ये: आनाय्यो दक्षिणाग्निः; otherwise आनेयः. */
object AnayyoNityeSutra : KrtAffixSutra(
    "3.1.127", "आनाय्योऽनित्ये",
    "अनित्य (दक्षिणाग्नि) अर्थ में आङ्-नी से ण्यत् निपातित है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("ण्यत्"),
) {
    override fun applies(it: KrtAsk) = it.root("नी") && it.pre == "आङ्" && it.says(DerivationalEnvironment.ANITYA)
    override fun readyForm(ask: KrtAsk) = "आनाय्य"
}
