package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.111 कर्मन्दकृशाश्वादिनिः: कर्मन्दिन्, कृशाश्विन्. */
object KarmandakrshashvadinihSutra : TaddhitaAffixSutra(
    "4.3.111", "कर्मन्दकृशाश्वादिनिः",
    "कर्मन्द, कृशाश्व से प्रकृत अर्थ में इनिँ होता है।",
    setOf(DerivationalMeaning.PROKTA), listOf("इनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कर्मन्द", "कृशाश्व")
}
