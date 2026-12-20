package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 2.4.48 इङश्च: before सन् इङ् is replaced by गम्: अधिजिगांसते (Kāśikā).
 */
object IngashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.48",
    text = "इङश्च",
    hindiExplanation = "सन् परे रहते इङ् को गम् आदेश होता है: अधिजिगांसते।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240048,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rootForAdesha("02.0041")
        ?.takeIf { sutra !in context.appliedSutras && context.meansSan }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceRootWith(root, "01.1137", sutra), "2.4.48 replaces the root ${root.surface}.")
    }
}
