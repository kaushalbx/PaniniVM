package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.1.2 तस्य परमाम्रेडितम्: the second of the two is called āmreḍita (Kāśikā). */
object TasyaParamAmreditamSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.2",
    text = "तस्य परमाम्रेडितम्",
    hindiExplanation = "द्विरुक्त का दूसरा रूप आम्रेडित कहलाता है।",
    type = SutraType.SAMJNA,
    chapter = 8,
    pada = 1,
    optional = false,
    kramaValue = 810002,
    role = SutraRole.Samjna,
    action = SutraAction.SAMJNA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.context.dvirvacana != null && context.terms.any { it.id == PARA } && context.samjnas.none { it.samjna == Samjna.AMREDITA }

    override fun apply(context: DerivationState) = DerivationChange(context.copy(samjnas = context.samjnas + SamjnaAssignment(PARA, Samjna.AMREDITA)), "8.1.2 calls the second ${context.terms.last().surface} āmreḍita.")
}
