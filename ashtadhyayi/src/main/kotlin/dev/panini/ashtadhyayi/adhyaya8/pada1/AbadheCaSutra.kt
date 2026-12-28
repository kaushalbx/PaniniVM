package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.1.10 आबाधे च: in the pain of the one who speaks, and it is treated as a bahuvrīhi: ग॒तग॑तः, ग॒तग॑ता (Kāśikā). */
object AbadheCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.10",
    text = "आबाधे च",
    hindiExplanation = "पीड़ा में द्वित्व होता है और कार्य बहुव्रीहि के समान होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 1,
    optional = false,
    kramaValue = 810010,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.undoubled()?.let { it.sense == DvirvacanaSense.ABADHA } == true

    override fun apply(context: DerivationState) = DerivationChange(context.doubled(sutra).purvaAsStem(sutra), "8.1.10: ${context.terms.single().surface} is said twice.")
}
