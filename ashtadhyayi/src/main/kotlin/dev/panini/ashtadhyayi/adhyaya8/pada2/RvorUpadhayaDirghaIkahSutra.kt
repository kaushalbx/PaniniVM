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
 * 8.2.76 र्वोरुपधाया दीर्घ इकः: when a dhātu ending in र् or व् ends a pada (8.1.16 पदस्य), the इक् before that
 * र्/व् becomes long. Kāśikā: गीः, धूः, पूः; गीर्भ्याम्, धूर्भ्याम्. The र्/व् must be the dhātu's own: a
 * क्विबन्त stem is the dhātu itself (गॄ + क्विप् → गिर्), so its final is the dhātu's. A stem written without its
 * dhātu is never assumed to have one.
 */
object RvorUpadhayaDirghaIkahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.76",
    text = "र्वोरुपधाया दीर्घ इकः",
    hindiExplanation = "पद के अन्त में आए धातु के रेफ या वकार की उपधा के इक् को दीर्घ होता है, जैसे गीः, धूः, पूः।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820076,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private val long = mapOf<Varna, Svara>(Svara.I to Svara.II, Svara.U to Svara.UU, Svara.R to Svara.RR)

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
        at >= 1 && isDhatuWhole(term) &&
            term.varnas[at] in setOf<Varna>(Vyanjana.RA, Vyanjana.VA) && term.varnas[at - 1] in long &&
            endsPada(state, index)
    }?.value

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val term = requireNotNull(target(context))
        val at = term.varnas.lastIndex - 1
        return DerivationChange(context.replaceTermVarna(term.id, at, listOf(long.getValue(term.varnas[at])), sutra),
            "8.2.76 lengthens the इक् before the pada-final र्/व् of the dhātu.")
    }
}
