package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.97 ई च गणः: before णि with चङ् the abhyāsa of गण has ई, or अ: अजीगणत्, अजगणत् (Kāśikā).
 */
object ICaGanahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.97",
    text = "ई च गणः",
    hindiExplanation = "चङ्परक णि परे रहते गण् के अभ्यास को ई होता है, और अ भी: अजीगणत्, अजगणत्।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 4,
    optional = true,
    kramaValue = 740097,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || context.cangNicRoot()?.sourceDhatuId !in setOf("10.0391")) return null
        return context.terms.firstOrNull { it.id == "abhyasa" }?.takeIf { it.varnas.size == 2 && it.varnas[1] == Svara.A && it.varnas[0] != Vyanjana.GA }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, 1, listOf(Svara.II), sutra), "7.4.97 gives ई in the abhyāsa of गण.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "7.4.97: the अ stands too, by च.", applied = false))
}
