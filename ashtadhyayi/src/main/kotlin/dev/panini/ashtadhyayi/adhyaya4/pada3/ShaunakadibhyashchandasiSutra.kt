package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.106 शौनकादिभ्यश्छन्दसि: शौनकिन्, वाजसनेयिन्. */
object ShaunakadibhyashchandasiSutra : TaddhitaAffixSutra(
    "4.3.106", "शौनकादिभ्यश्छन्दसि",
    "शौनक, वाजसनेय से प्रकृत अर्थ में णिनिँ होता है।",
    setOf(DerivationalMeaning.PROKTA), listOf("णिनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शौनक", "वाजसनेय")
}
