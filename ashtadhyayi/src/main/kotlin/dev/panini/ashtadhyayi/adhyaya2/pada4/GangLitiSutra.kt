package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 2.4.49 गाङ् लिटि: before लिट् इङ् is replaced by गाङ्: अधिजगे, अधिजगाते, अधिजगिरे (Kāśikā).
 */
object GangLitiSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.49",
    text = "गाङ् लिटि",
    hindiExplanation = "लिट् परे रहते इङ् को गाङ् आदेश होता है: अधिजगे।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240049,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rootForAdesha("02.0041")
        ?.takeIf { sutra !in context.appliedSutras && context.meansLit }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceRootWithForm(root, "गा", ItStatus.ANIT, sutra), "2.4.49 replaces the root ${root.surface}.")
    }
}
