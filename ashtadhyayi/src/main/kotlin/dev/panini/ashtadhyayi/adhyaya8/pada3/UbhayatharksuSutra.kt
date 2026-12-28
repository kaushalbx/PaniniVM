package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.3.8 उभयथर्क्षु: in a ṛk the न् of 8.3.7 becomes रु or stays: तस्मिंस्त्वा दधाति / तस्मिन्त्वा दधाति. The word continues into 8.3.9 (आदित्यान् हवामहे), and
 * by some teachers into 8.3.10 (नॄन् पाहि). It settles which of the two is meant; the sūtra concerned then makes the रु, after 8.3.2–8.3.4 have
 * looked at the sound before it.
 */
object UbhayatharksuSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.8",
    text = "उभयथर्क्षु",
    hindiExplanation = "ऋचाओं में पदान्त न् को रु विकल्प से होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830008,
    role = SutraRole.Vidhi,
    action = SutraAction.NIYAMA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = setOf("8.3.2", "8.3.3", "8.3.4", "8.3.7", "8.3.9", "8.3.10"),
), DerivationSutra {
    private fun target(state: DerivationState): Pair<String, String>? {
        if (!state.context.has(DerivationalEnvironment.RK) && !state.context.has(DerivationalEnvironment.ANTAHPADA)) return null
        val left = listOfNotNull(chaviRutvaTarget(state), dirghadRutvaTarget(state), nrnRutvaTarget(state)).firstOrNull { word ->
            state.boundaryRuleBlocks.keys.none { it.sutra == sutra && it.leftId == word.id } } ?: return null
        return left.id to state.terms[state.terms.indexOf(left) + 1].id
    }

    override fun matches(context: DerivationState) = target(context) != null

    override val hasAlternatives = true

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val (left, right) = requireNotNull(target(state))
        val settled = state.blockAtBoundary(sutra, left, right, sutra)
        return listOf(
            DerivationChange(settled, "8.3.8: in a ṛk the न् becomes रु (one option).", advancesTripadiFrontier = false),
            DerivationChange(listOf("8.3.7", "8.3.9", "8.3.10").fold(settled) { it, rule -> it.blockAtBoundary(rule, left, right, sutra) },
                "8.3.8: in a ṛk the न् stays (the other option).", advancesTripadiFrontier = false))
    }
}
