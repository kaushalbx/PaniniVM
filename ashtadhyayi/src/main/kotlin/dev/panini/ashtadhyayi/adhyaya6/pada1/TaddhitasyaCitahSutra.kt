package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.164 तद्धितस्य, with चितः from 6.1.163: कौ॒ञ्जा॒य॒नाः of 4.1.98 च्फञ्, where the ञ् would otherwise accent the first vowel (Kāśikā).
 */
object TaddhitasyaCitahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.164",
    text = "तद्धितस्य",
    hindiExplanation = "चित् तद्धित का अन्त उदात्त होता है, चाहे वह ञित् भी हो: कौञ्जायनाः।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610164,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.TADDHITA_CIT in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.1.164 accents the word with ${step.name}.")
    }
}
