package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.core.KrtAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.2.64 मो नो धातोः: a dhātu's म् that ends a pada becomes न्: प्रशान्, प्रतान्. As in 8.2.76, the म् must be the
 * dhātu's own: a क्विबन्त stem is the dhātu itself (प्र + शम् + क्विप् → प्रशाम्).
 */
object MoNoDhatohSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.64",
    text = "मो नो धातोः",
    hindiExplanation = "पद के अन्त में आए धातु के म् को न् होता है, जैसे प्रशान्।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820064,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {

    /**
     * The whole term is a dhātu: a क्विबन्त prātipadika formed from it. A root still taking its affixes is not yet a
     * pada, so it is not read here.
     */
    private fun isDhatuWhole(term: DerivationTerm) =
        term.kind == TermKind.PRATIPADIKA && term.sourceDhatuId != null && KrtAffix.KVIP.upadesha in term.sourceSuffixUpadeshas

    /** The term ends its pada: it is a pada itself (1.4.17), or every term after it in the word is empty. */
    private fun endsPada(state: DerivationState, index: Int): Boolean {
        val term = state.terms[index]
        if (state.samjnas.any { it.targetId == term.id && it.samjna == Samjna.PADA }) return true
        val rest = state.terms.drop(index + 1)
        return rest.isNotEmpty() && rest.all { it.varnas.isEmpty() } &&
            state.samjnas.any { s -> s.samjna == Samjna.PADA && rest.any { it.id == s.targetId } }
    }

    private fun target(state: DerivationState): DerivationTerm? = state.terms.withIndex().firstOrNull { (index, term) ->
        val at = term.varnas.lastIndex
        at >= 1 && isDhatuWhole(term) && term.varnas[at] == Vyanjana.MA && endsPada(state, index)
    }?.value

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val term = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(term.id, term.varnas.lastIndex, listOf(Vyanjana.NA), sutra),
            "8.2.64: the pada-final म् of the dhātu becomes न्.")
    }
}
