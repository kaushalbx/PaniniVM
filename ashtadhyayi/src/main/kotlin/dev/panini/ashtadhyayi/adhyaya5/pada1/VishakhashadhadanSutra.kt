package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 5.1.110 विशाखाषाढादण् मन्थदण्डयोः: वैशाख, आषाढ.
 *
 * Vārttika: `CudadibhyaVartika`.
 */
object VishakhashadhadanSutra : TaddhitaAffixSutra(
    "5.1.110", "विशाखाषाढादण् मन्थदण्डयोः",
    "विशाखा, आषाढ से प्रकृत अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.PRAYOJANA), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("विशाखा", "आषाढ")
}
