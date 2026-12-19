package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.core.KrtAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.2.65 म्वोश्च: a dhātu's final म् becomes न् before म् or व्, inside the word as well (अपदान्तार्थ आरम्भः). Kāśikā:
 * अगन्म, अगन्व (शप् dropped by 2.4.73 in the Veda), जगन्वान् (क्वसु without इट्, 7.2.68).
 */
object MvoshCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.65",
    text = "म्वोश्च",
    hindiExplanation = "म् या व् परे होने पर धातु के अन्तिम म् को न् होता है, जैसे जगन्वान्।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820065,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun isDhatu(term: DerivationTerm) = (term.kind == TermKind.DHATU && term.id != "abhyasa") ||
        (term.kind == TermKind.PRATIPADIKA && term.sourceDhatuId != null && KrtAffix.KVIP.upadesha in term.sourceSuffixUpadeshas)

    private fun target(state: DerivationState): DerivationTerm? = state.terms.withIndex().firstOrNull { (index, term) ->
        val next = state.terms.drop(index + 1).flatMap { it.varnas }.firstOrNull()
        isDhatu(term) && term.varnas.size >= 2 && term.varnas.last() == Vyanjana.MA && next in setOf(Vyanjana.MA, Vyanjana.VA)
    }?.value

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val term = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(term.id, term.varnas.lastIndex, listOf(Vyanjana.NA), sutra),
            "8.2.65: the dhātu's final म् becomes न् before म् or व्.")
    }
}
