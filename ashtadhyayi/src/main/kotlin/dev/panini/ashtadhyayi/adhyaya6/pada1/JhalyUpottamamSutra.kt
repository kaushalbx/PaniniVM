package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.180 झल्युपोत्तमम्: where such an ending begins with a झल् and the word has three vowels or more, its last but one is udātta: प॒ञ्चभिः॑,
 * स॒प्तभिः॑, च॒तुर्भिः॑ (Kāśikā).
 */
object JhalyUpottamamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.180",
    text = "झल्युपोत्तमम्",
    hindiExplanation = "षट्, त्रि, चतुर् से झलादि विभक्ति परे हो तो उपोत्तम उदात्त होता है: पञ्चभिः, सप्तभिः।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610180,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.SHAT_JHALADI in context.context.svaraStep?.marks.orEmpty() && context.context.svaraStep?.sup?.chandas != false // else 6.1.181

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.last - 1, sutra), "6.1.180 accents the word with ${step.name}.")
    }
}
