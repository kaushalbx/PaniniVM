package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.51 कुमारशीर्षयोर्णिनिः: कुमारघातिन्, शीर्षघातिन्. */
object KumarashirshayorNinihSutra : KrtAffixSutra(
    "3.2.51", "कुमारशीर्षयोर्णिनिः",
    "कुमार और शीर्ष उपपद रहते हन् से णिनि होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("णिनिँ"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("कुमार", "शीर्ष") && it.root("हन्")
}
