package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.1.19 आमन्त्रितस्य च (पदात् 8.1.17, अनुदात्तं सर्वम् 8.1.18): a vocative after another word of the sentence, and not at the start of a pāda, is wholly anudātta: पचसि दे॒व॒द॒त्त॒ (Kāśikā).
 */
object AmantritasyaCaPadatSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.19",
    text = "आमन्त्रितस्य च",
    hindiExplanation = "पद से परे सम्बोधन सर्वथा अनुदात्त होता है: पचसि देवदत्त।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 1,
    optional = false,
    kramaValue = 810019,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.AMANTRITA_AFTER_PADA in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState) =
        DerivationChange(context.copy(svaraAssignments = emptyList()), "8.1.19 makes every vowel of ${context.context.svaraStep?.name} anudātta.")
}
