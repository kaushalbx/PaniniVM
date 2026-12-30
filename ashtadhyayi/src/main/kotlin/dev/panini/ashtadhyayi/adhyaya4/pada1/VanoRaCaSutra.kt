package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.*

/**
 * 4.1.7 वनो र च: after a stem made with वनिप्, क्वनिप् or ङ्वनिप् comes ङीप्, and र् stands for its न्: धीवरी, शर्वरी. In a बहुव्रीहि it is optional, for the
 * word अन्यतरस्याम् of 4.1.13 (बहुधीवा, बहुधीवरी). After a root in हश् neither the ङीप् nor the र् is given (वनो न हशः): सहयुध्वन्.
 */
object VanoRaCaSutra : StriAffixSutra(
    "4.1.7", "वनो र च",
    "वन्नन्त प्रातिपदिक से स्त्रीत्व में ङीप् होता है और अन्त्य न् को र् होता है।",
    "ङीप्", blocks = setOf("4.1.5", "4.1.12", "4.1.13", "4.1.28"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isInVan() && !stem.rootEndsInHash()

    override fun declinable(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.BAHUVRIHI)

    override fun shape(state: DerivationState, stem: DerivationTerm) = state.finalBecomes(stem, Vyanjana.RA)
}

internal fun DerivationTerm.isInVan() = madeWith("वनिप्", "क्वनिप्", "ङ्वनिप्") && varnas.takeLast(3) == listOf(Vyanjana.VA, Svara.A, Vyanjana.NA)

internal fun DerivationTerm.rootEndsInHash() = sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it) }?.derivationalSurface?.toVarnas()?.last()
    ?.let { Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.HAS, it) } == true
