package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 2.4.41 वेञो वयिः: before लिट् वेञ् is optionally replaced by वय् (the इ of वयि is for pronunciation): उवाय, ऊयतुः, beside
 * ववौ, ववतुः (Kāśikā).
 */
object VenoVayihSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.41",
    text = "वेञो वयिः",
    hindiExplanation = "लिट् परे रहते वेञ् को विकल्प से वय् आदेश होता है: उवाय, ववौ।",
    type = SutraType.VIBHASHA,
    chapter = 2,
    pada = 4,
    optional = true,
    kramaValue = 240041,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    blocks = setOf("6.1.45"),
), DerivationSutra {
    override val appliesByDefault = false

    private fun root(context: DerivationState) = context.rootForAdesha("01.1161")
        ?.takeIf { sutra !in context.appliedSutras && context.meansLit }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceRootWithForm(root, "वय्", ItStatus.SET, sutra), "2.4.41 replaces the root ${root.surface}.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "2.4.41 declined: the root stays.", applied = false))
}
