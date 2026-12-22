package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.58 विभाषा चेः: before सन् and लिट् the च् of चि after the abhyāsa optionally becomes क्: चिकाय or चिचाय, चिकीषति or चिचीषति (Kāśikā).
 */
object VibhashaCehSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.58",
    text = "विभाषा चेः",
    hindiExplanation = "सन् और लिट् परे रहते अभ्यास से परे चि के चकार को विकल्प से ककार होता है: चिकाय, चिचाय।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 3,
    optional = true,
    kramaValue = 730058,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override val appliesByDefault = false

    private fun root(context: DerivationState): DerivationTerm? {
        if (context.terms.any { it.upadesha == "यङ्" && it.varnas.isNotEmpty() } || sutra in context.appliedSutras || context.terms.none { it.id == "abhyasa" }) return null
        return context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }
            ?.takeIf { it.sourceDhatuId == "05.0005" && it.varnas.firstOrNull() == Vyanjana.CA && (context.effectiveContext.rupa.lakara == Lakara.LIT || "सन्" in context.effectiveContext.requestedSanadi) }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.replaceTermVarna(requireNotNull(root(context)).id, 0, listOf(Vyanjana.KA), sutra), "7.3.58 gives the root its guttural after the abhyāsa.")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "7.3.58 declined: the palatal stays.", applied = false))
}
