package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.SanadiAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAffix
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.4.4 लोपः पिबतेरीच्चाभ्यासस्य: before णि and चङ् the upadhā of पा (पिबति) is dropped and the abhyāsa takes ई: अपीप्यत्,
 * अपीप्यताम्. The doubling has already been done with the vowel in place (स्थानिवद्भाव, Kāśikā).
 */
object LopahPibaterIccabhyasasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.4",
    text = "लोपः पिबतेरीच्चाभ्यासस्य",
    hindiExplanation = "णि और चङ् परे होने पर पा (पिबति) की उपधा का लोप और अभ्यास को ईकार होता है: अपीप्यत्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740004,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    blocks = setOf("7.4.1"),
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || "3.1.48" !in context.appliedSutras) return null
        // The णि itself is gone by now (6.4.51 णेरनिटि).
        if ("णिच्" !in context.effectiveContext.requestedSanadi && context.terms.none { it.matchesAffix(SanadiAffix.NIC) } ||
            context.terms.none { it.id == "abhyasa" } || "7.4.60" !in context.appliedSutras) return null
        return context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId == "01.1074" }
            ?.takeIf { it.varnas.size == 3 && it.varnas[1] in setOf(Svara.A, Svara.AA) && it.varnas[2] == Vyanjana.YA }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        val dropped = context.replaceTermVarna(root.id, 1, emptyList(), sutra)
        val abhyasa = dropped.terms.first { it.id == "abhyasa" }
        val state = if (abhyasa.varnas.lastOrNull() == Svara.II) dropped
            else dropped.replaceTermVarna(abhyasa.id, abhyasa.varnas.lastIndex, listOf(Svara.II), sutra)
        return DerivationChange(state, "7.4.4 drops the upadhā of पाय् and gives the abhyāsa ई.")
    }
}
