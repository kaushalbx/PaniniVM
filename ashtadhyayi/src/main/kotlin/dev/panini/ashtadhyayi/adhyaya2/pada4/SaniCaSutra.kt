package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 2.4.47 सनि च: before सन् too इण् (and इक्) is replaced by गम्, unless it means understanding (प्रतीषिषति): जिगमिषति,
 * अधिजिगमिषति (Kāśikā).
 */
object SaniCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.47",
    text = "सनि च",
    hindiExplanation = "सन् परे रहते ज्ञान से भिन्न अर्थ में इण् को गम् आदेश होता है: जिगमिषति।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240047,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rootForAdesha("02.0040", "02.0042")
        ?.takeIf { sutra !in context.appliedSutras && context.meansSan && !context.effectiveContext.has(DerivationalEnvironment.BODHANA) }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceRootWith(root, "01.1137", sutra), "2.4.47 replaces the root ${root.surface}.")
    }
}
