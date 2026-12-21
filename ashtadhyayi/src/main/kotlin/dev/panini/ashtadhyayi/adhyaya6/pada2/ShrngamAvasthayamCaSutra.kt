package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.115 शृङ्गमवस्थायां च: ऋ॒ष्य॒शृङ्गः॑, गो॒शृङ्गः॑; but स्थू॒लशृ॑ङ्गः (Kāśikā). The sense is the speaker's to state.
 */
object ShrngamAvasthayamCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.115",
    text = "शृङ्गमवस्थायां च",
    hindiExplanation = "आयु की अवस्था, नाम और उपमा में शृङ्ग आदि में उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620115,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.second == "शृङ्ग" && ((SamasaSense.AVASTHA in s.senses) || (SamasaSense.SAMJNA in s.senses) || (SamasaSense.AUPAMYA in s.senses))

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.115: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
