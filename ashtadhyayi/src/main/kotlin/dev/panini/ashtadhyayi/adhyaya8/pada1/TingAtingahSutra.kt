package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.1.28 तिङ्ङतिङः: a finite verb after a word that is not one is wholly anudātta: देवदत्तः प॒च॒ति॒; but भवति पच॑ति (Kāśikā). After यत्, यदि, चेत् and the
 * like (8.1.30) and after a form of यद् (8.1.66) it keeps its accent.
 */
object TingAtingahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.28",
    text = "तिङ्ङतिङः",
    hindiExplanation = "अतिङन्त पद से परे तिङन्त पद सर्वथा अनुदात्त होता है: देवदत्तः पचति।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 1,
    optional = false,
    kramaValue = 810028,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.TIN_AFTER_ATIN in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState) =
        DerivationChange(context.copy(svaraAssignments = emptyList()), "8.1.28 makes every vowel of ${context.context.svaraStep?.name} anudātta.")
}
