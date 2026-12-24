package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.core.TaddhitaAffix
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalMeaning
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Varna

/** Shared by the affix sūtras 5.3.9–5.3.25. */
internal object PragdisiyaOperations {
    /** Whether one of [stems] (any stem when null) stands alone and [meanings] holds what is meant. */
    fun awaitsAffix(state: DerivationState, meanings: Set<DerivationalMeaning>, stems: Set<String>?): Boolean =
        state.context.requestedMeaning in meanings && "5.3.1" in state.activeAdhikaras && "5.3.2" in state.activeAdhikaras &&
            state.allEffectiveTerms.singleOrNull()?.let { it.kind == TermKind.PRATIPADIKA && (stems == null || it.upadesha in stems) } == true

    fun add(state: DerivationState, affix: TaddhitaAffix, sutra: String): DerivationState = state.addTerm(if (affix == TaddhitaAffix.TASIL) PancamyasTasilSutra.tasil(sutra) else DerivationTerm(
        affix.name.lowercase(), affix.upadesha, TermKind.PRATYAYA, upadesha = affix.upadesha, createdBySutra = sutra,
        itProcessingPhase = ItProcessingPhase.RAW_UPADESHA, sourceTaddhitaAffix = affix))

    /** The stem, still as taught, directly before an affix of this section. */
    fun stemBefore(state: DerivationState, stems: Set<String>, accepts: (List<Varna>) -> Boolean): DerivationTerm? {
        if (state.terms.size != 2) return null
        val (stem, affix) = state.terms
        return stem.takeIf { it.kind == TermKind.PRATIPADIKA && it.upadesha in stems && it.varnas == it.upadeshaVarnas &&
            affix.sourceTaddhitaAffix in TaddhitaAffix.PRAGDISIYA && accepts(affix.varnas) }
    }

    fun replace(state: DerivationState, stem: DerivationTerm, by: List<Varna>, sutra: String): DerivationState =
        state.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, by, emptyMap(), sutra)
}
