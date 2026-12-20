package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.161 अनुदात्तस्य च यत्रोदात्तलोपः: where an udātta vowel is dropped before an anudātta, the first vowel of that anudātta becomes
 * udātta: प॒थः, प॒था, कु॒मा॒री (Kāśikā); likewise क॒र्ता in लुट्, where डा has taken away the आस् of तास्.
 */
object AnudattasyaCaYatrodattalopahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.161",
    text = "अनुदात्तस्य च यत्रोदात्तलोपः",
    hindiExplanation = "जिस अनुदात्त के परे रहते उदात्त का लोप हो, उस अनुदात्त का आदि उदात्त होता है: कुमारी, पथः।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610161,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.UDATTA_LOPA in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.first, sutra), "6.1.161 accents the word with ${step.name}.")
    }
}
