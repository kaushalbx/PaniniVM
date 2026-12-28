package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.101 अन्येष्वपि दृश्यते: अज, द्विज. */
object AnyeshvapiDrshyateSutra : KrtAffixSutra(
    "3.2.101", "अन्येष्वपि दृश्यते",
    "भूत में अन्य उपपद रहते भी जन् से ड होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("ड"),
) {
    override fun applies(it: KrtAsk) = it.upapada != null && (it.sup || it.apadana && it.says(JATI)) && it.root("जन्")
}
