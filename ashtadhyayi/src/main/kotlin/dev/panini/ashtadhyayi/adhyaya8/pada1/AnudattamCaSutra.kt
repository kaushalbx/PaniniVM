package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.1.3 अनुदात्तं च: the āmreḍita is wholly anudātta: भुङ्क्तेभु॒ङ्क्ते॒ (Kāśikā). */
object AnudattamCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.3",
    text = "अनुदात्तं च",
    hindiExplanation = "आम्रेडित अनुदात्त होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 1,
    optional = false,
    kramaValue = 810003,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.samjnas.any { it.samjna == Samjna.AMREDITA } && !context.isKarmadharayavat() && sutra !in context.appliedSutras

    override fun apply(context: DerivationState) = DerivationChange(context, "8.1.3 makes every vowel of the second ${context.terms.last().surface} anudātta.")
}
