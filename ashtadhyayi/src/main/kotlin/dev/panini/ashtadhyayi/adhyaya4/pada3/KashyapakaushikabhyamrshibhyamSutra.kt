package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.103 काश्यपकौशिकाभ्यामृषिभ्यां णिनिः: काश्यपिन्, कौशिकिन्. */
object KashyapakaushikabhyamrshibhyamSutra : TaddhitaAffixSutra(
    "4.3.103", "काश्यपकौशिकाभ्यामृषिभ्यां णिनिः",
    "काश्यप, कौशिक से प्रकृत अर्थ में णिनिँ होता है।",
    setOf(DerivationalMeaning.PROKTA), listOf("णिनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("काश्यप", "कौशिक")
}
