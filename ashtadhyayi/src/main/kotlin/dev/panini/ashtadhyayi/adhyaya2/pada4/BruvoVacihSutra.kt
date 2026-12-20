package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 2.4.53 ब्रुवो वचिः: in the ārdhadhātuka ब्रूञ् is replaced by वच्, in both padas (1.1.56): वक्ता, वक्तुम्, ऊचे, वक्ष्यते (Kāśikā).
 */
object BruvoVacihSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.53",
    text = "ब्रुवो वचिः",
    hindiExplanation = "आर्धधातुक विषय में ब्रू को वच् आदेश होता है: वक्ता, ऊचे।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240053,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rootForAdesha("02.0039")
        ?.takeIf { sutra !in context.appliedSutras && context.ardhadhatukaVishaya() }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceRootWith(root, "02.0058", sutra), "2.4.53 replaces the root ${root.surface}.")
    }
}
