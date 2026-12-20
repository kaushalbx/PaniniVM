package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.30 विभाषा श्वेः: before लिट् and यङ् श्वि optionally takes samprasāraṇa: शुशाव, शुशुवतुः, शोशूयते, beside शिश्वाय,
 * शिश्वियतुः, शेश्वीयते. Where the root does not take it, neither does the abhyāsa by 6.1.17, nor the root by 6.1.15 (Kāśikā).
 */
object VibhashaShvehSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.30",
    text = "विभाषा श्वेः",
    hindiExplanation = "लिट् और यङ् परे रहते श्वि को विकल्प से सम्प्रसारण होता है: शुशाव, शिश्वाय।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610030,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    /** श्वि before लिट्, whose samprasāraṇa this rule alone decides. */
    internal fun governs(context: DerivationState): Boolean =
        context.effectiveContext.rupa.lakara == Lakara.LIT && context.terms.any { it.kind == TermKind.DHATU && it.sourceDhatuId == "01.1165" }

    private fun root(context: DerivationState) = context.rootForAdesha("01.1165")
        ?.takeIf { sutra !in context.appliedSutras && (context.meansLit || context.meansYang) }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.replaceRootWithForm(requireNotNull(root(context)), "शु", ItStatus.SET, sutra), "6.1.30 gives श्वि samprasāraṇa (with 6.1.108).")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.1.30 declined: the root stays.", applied = false))
}
