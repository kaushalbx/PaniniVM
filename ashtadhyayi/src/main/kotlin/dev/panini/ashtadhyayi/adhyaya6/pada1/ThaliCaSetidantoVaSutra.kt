package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.196 थलि च सेटीडन्तो वा: before थल् with इट् the इट्, the end or the beginning is udātta by turns, and otherwise the vowel before the affix by 6.1.193:
 * लु॒लवि॑थ, लु॒ल॒विथ॑, लु॒ल॒वि॒थ, लुल॑विथ (Kāśikā). The last of these rules, 6.1.193, is given first here.
 */
object ThaliCaSetidantoVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.196",
    text = "थलि च सेटीडन्तो वा",
    hindiExplanation = "सेट् थल् में इट्, अन्त, आदि अथवा प्रत्यय से पूर्व का स्वर उदात्त होता है: लुलविथ।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610196,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.SET_THAL in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.1.196 accents the word with ${step.name}.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val step = requireNotNull(state.context.svaraStep)
        return listOf(step.before, step.first, step.last, step.start).distinct().map { DerivationChange(state.placeSvara(it, sutra), "6.1.196 accents vowel ${it + 1} with ${step.name}.") }
    }

    override val hasAlternatives = true
}
