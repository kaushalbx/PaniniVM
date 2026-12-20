package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 2.4.37 लुङ्सनोर्घसॢ: अद् is replaced by घसॢ before लुङ् and सन्: अघसत्, जिघत्सति (Kāśikā).
 */
object LungsanorGhaslSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.37",
    text = "लुङ्सनोर्घसॢ",
    hindiExplanation = "लुङ् और सन् परे रहते अद् को घसॢ आदेश होता है, जैसे अघसत्, जिघत्सति।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240037,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rootForAdesha("02.0001", "02.9901")
        ?.takeIf { sutra !in context.appliedSutras && (context.meansLung || context.meansSan) }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceRootWith(root, "01.0812", sutra), "2.4.37 replaces the root ${root.surface}.")
    }
}
