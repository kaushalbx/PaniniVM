package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.139 तुन्दिवलिवटेर्भः: तुन्दिभ, वलिभ, वटिभ. */
object TundivalivaterBhahSutra : TaddhitaAffixSutra(
    "5.2.139", "तुन्दिवलिवटेर्भः",
    "तुन्दि, वलि और वटि से मत्वर्थ में भ होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("भ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("तुन्दि", "वलि", "वटि")
}
