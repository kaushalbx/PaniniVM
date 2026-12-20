package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 2.4.55 वा लिटि: before लिट् चक्षिङ् is optionally replaced by ख्याञ्: आचख्यौ, beside आचचक्षे (Kāśikā).
 */
object VaLitiSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.55",
    text = "वा लिटि",
    hindiExplanation = "लिट् परे रहते चक्षिङ् को विकल्प से ख्याञ् आदेश होता है: आचख्यौ, आचचक्षे।",
    type = SutraType.VIBHASHA,
    chapter = 2,
    pada = 4,
    optional = true,
    kramaValue = 240055,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rootForAdesha("02.0007")
        ?.takeIf { sutra !in context.appliedSutras && context.meansLit }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceRootWith(root, "02.0055", sutra), "2.4.55 replaces the root ${root.surface}.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        // Only ख्याञ् allows the parasmaipada; चक्ष् itself is ङित्.
        if (state.effectiveContext.rupa.pada == PadaType.PARASMAIPADA) listOf(apply(state)) else listOf(apply(state), DerivationChange(state, "2.4.55 declined: the root stays.", applied = false))
}
