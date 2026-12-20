package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 2.4.40 लिट्यन्यतरस्याम्: before लिट् अद् is optionally replaced by घसॢ: जघास, जक्षतुः, beside आद, आदतुः (Kāśikā).
 */
object LityAnyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.40",
    text = "लिट्यन्यतरस्याम्",
    hindiExplanation = "लिट् परे रहते अद् को विकल्प से घसॢ आदेश होता है: जघास, आद।",
    type = SutraType.VIBHASHA,
    chapter = 2,
    pada = 4,
    optional = true,
    kramaValue = 240040,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override val appliesByDefault = false

    private fun root(context: DerivationState) = context.rootForAdesha("02.0001", "02.9901")
        ?.takeIf { sutra !in context.appliedSutras && context.meansLit }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceRootWith(root, "01.0812", sutra), "2.4.40 replaces the root ${root.surface}.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "2.4.40 declined: the root stays.", applied = false))
}
