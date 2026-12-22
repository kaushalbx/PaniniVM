package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.adhyaya3.pada1.isBhavaKarman
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 2.4.51 णौ च संश्चङोः: before a णि that सन् or चङ् follows, इङ् is optionally गाङ्: अध्यजीगपत् or अध्यापिपत् (Kāśikā).
 */
object NauCaSamshcangohSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.51",
    text = "णौ च संश्चङोः",
    hindiExplanation = "सन् और चङ् परक णि परे रहते इङ् को विकल्प से गाङ् आदेश होता है: अध्यजीगपत्, अध्यापिपत्।",
    type = SutraType.VIBHASHA,
    chapter = 2,
    pada = 4,
    optional = true,
    kramaValue = 240051,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun root(context: DerivationState) = context.rootForAdesha("02.0041")?.takeIf {
        it.varnas == listOf(Svara.I) && context.meansNic && (context.meansSan || context.effectiveContext.rupa.lakara == Lakara.LUNG && !context.isBhavaKarman())
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.replaceRootWithForm(requireNotNull(root(context)), "गा", ItStatus.ANIT, sutra), "2.4.51 replaces इङ् with गाङ्.")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "2.4.51 declined: इङ् stays.", applied = false))
}
