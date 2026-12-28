package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.135 सुट् कात् पूर्वः: a heading up to 6.1.157. The augment of the following sūtras is सुट्, and it stands before the क्: संस्कर्ता, संस्कर्तुम्. Those sūtras add it
 * themselves, so the heading changes no state.
 */
object SutKatPurvahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.135",
    text = "सुट् कात् पूर्वः",
    hindiExplanation = "यहाँ से 6.1.157 तक सुट् आगम होता है और वह ककार से पहले आता है।",
    type = SutraType.ADHIKARA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610135,
    role = SutraRole.Anuvrtti,
    action = SutraAction.ADHIKARA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.135 heading.")
}
