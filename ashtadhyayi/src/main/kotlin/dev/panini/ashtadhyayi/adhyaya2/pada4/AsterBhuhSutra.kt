package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 2.4.52 अस्तेर्भूः: in the ārdhadhātuka the adādi अस् is replaced by भू: भविता, भविष्यति, भवितुम् (Kāśikā). The अस् that
 * 3.1.40 adds after आम् stays as it is (ईहामास), since कृञ् there names it: no substitute reaches it.
 */
object AsterBhuhSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.52",
    text = "अस्तेर्भूः",
    hindiExplanation = "आर्धधातुक विषय में अस् को भू आदेश होता है: भविता, भविष्यति, बभूव।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240052,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rootForAdesha("02.0060")
        ?.takeIf { sutra !in context.appliedSutras && context.ardhadhatukaVishaya() && !context.effectiveContext.has(DerivationalEnvironment.ANUPRAYOGA) }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceRootWith(root, "01.0001", sutra), "2.4.52 replaces the root ${root.surface}.")
    }
}
