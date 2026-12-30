package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.38 मनोरौ वा: मनावी, मनायी or मनु, the wife of मनु. */
object ManorAuVaSutra : StriAffixSutra(
    "4.1.38", "मनोरौ वा",
    "मनु के अन्त्य को विकल्प से औ या उदात्त ऐ और ङीप् होता है।",
    "ङीप्", vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.isIn("मनु") && state.says(DerivationalEnvironment.PUMYOGA)

    override fun applyAll(state: DerivationState): List<DerivationChange> = super.applyAll(state).let { all ->
        listOf(all[0], all[0].copy(state = all[0].state.replaceTermVarna(state.terms.single().id, state.terms.single().varnas.lastIndex, listOf(Svara.AI), sutra)), all[1])
    }

    override fun shape(state: DerivationState, stem: DerivationTerm) = state.finalBecomes(stem, Svara.AU)
}
