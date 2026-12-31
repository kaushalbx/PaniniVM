package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.69 विभाषा चिण्णमुलोः: लभ् takes नुम् optionally before चिण् and णमुल्: अलाभि or अलम्भि, लाभंलाभम् or लम्भंलम्भम्. The option is fixed in its place
 * (व्यवस्थितविभाषा, Kāśikā): after an upasarga the नुम् is always there: प्रालम्भि, प्रलम्भंप्रलम्भम्.
 */
object VibhashaCinnamulohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.69",
    text = "विभाषा चिण्णमुलोः",
    hindiExplanation = "चिण् और णमुल् परे रहते लभ् को विकल्प से नुम् होता है: अलाभि, अलम्भि।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 1,
    optional = true,
    kramaValue = 710069,
    role = SutraRole.Apavada,
    action = SutraAction.AGAMA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun root(context: DerivationState): DerivationTerm? = context.terms.zipWithNext().firstOrNull { (root, affix) ->
        root.sourceDhatuId == "01.1130" && root.varnas.takeLast(2) == listOf(Svara.A, Vyanjana.BHA) &&
            affix.upadesha in setOf("चिण्", "णमुल्") && !affix.itProcessingPending }?.first

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, root.varnas.lastIndex, 1, listOf(Vyanjana.MA, Vyanjana.BHA), mapOf(1 to 0), sutra),
            "7.1.69 adds नुम् to लभ् before ${context.terms[context.terms.indexOf(root) + 1].upadesha}.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        if (state.effectiveContext.upasargas.isNotEmpty() || state.terms.any { term -> state.samjnas.any { it.targetId == term.id && it.samjna == Samjna.UPASARGA } }) listOf(apply(state))
        else listOf(apply(state), DerivationChange(state, "7.1.69 declined: no नुम्.", applied = false))
}
