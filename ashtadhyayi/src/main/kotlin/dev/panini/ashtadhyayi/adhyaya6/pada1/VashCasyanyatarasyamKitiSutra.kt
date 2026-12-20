package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.39 वश्चास्यान्यतरस्यां किति: before a kit लिट् ending the य् of वय् (2.4.41) optionally becomes व्: ऊवतुः, beside ऊयतुः.
 * By 6.1.38 लिटि वयो यः that य् itself never takes samprasāraṇa (Kāśikā).
 */
object VashCasyanyatarasyamKitiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.39",
    text = "वश्चास्यान्यतरस्यां किति",
    hindiExplanation = "कित् लिट् परे रहते वय् के य् को विकल्प से व् होता है: ऊवतुः, ऊयतुः।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610039,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override val appliesByDefault = false

    private fun root(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || "2.4.41" !in context.appliedSutras) return null
        if ("1.2.5" !in context.terms.last().establishedBySutras) return null
        return context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }?.takeIf { it.varnas.lastOrNull() == Vyanjana.YA }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.VA), sutra), "6.1.39 makes the य् of वय् व्.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.1.39 declined: वय् keeps its य्.", applied = false))
}
