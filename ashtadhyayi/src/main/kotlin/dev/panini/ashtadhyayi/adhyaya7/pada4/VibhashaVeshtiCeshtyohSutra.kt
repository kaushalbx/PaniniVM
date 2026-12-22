package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.96 विभाषा वेष्टिचेष्ट्योः: before णि with चङ् the abhyāsa of वेष्ट् and चेष्ट् may have अ: अववेष्टत्, अविवेष्टत्; अचचेष्टत्, अचिचेष्टत् (Kāśikā). It comes once 7.4.59 has shortened the abhyāsa.
 */
object VibhashaVeshtiCeshtyohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.96",
    text = "विभाषा वेष्टिचेष्ट्योः",
    hindiExplanation = "चङ्परक णि परे रहते वेष्ट् और चेष्ट् के अभ्यास को विकल्प से अ होता है: अववेष्टत्, अविवेष्टत्।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 4,
    optional = true,
    kramaValue = 740096,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || context.cangNicRoot()?.sourceDhatuId !in setOf("01.0288", "01.0289")) return null
        return context.terms.firstOrNull { it.id == "abhyasa" }?.takeIf { it.varnas.size == 2 && it.varnas[1] == Svara.I && it.varnas[0] != Vyanjana.GA }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, 1, listOf(Svara.A), sutra), "7.4.96 gives अ in the abhyāsa.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "7.4.96 declined: the इ stays.", applied = false))
}
