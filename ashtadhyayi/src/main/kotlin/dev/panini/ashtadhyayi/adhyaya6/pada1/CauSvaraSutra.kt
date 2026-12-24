package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.222 चौ: before अञ्च् reduced to च् the end of what precedes is udātta, against 6.1.161: द॒धीचः॑, द॒धीचा॑, म॒धूचे॑ (Kāśikā).
 */
object CauSvaraSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.222",
    text = "चौ",
    hindiExplanation = "लुप्तनकार अञ्च् के च् परे रहते पूर्व का अन्त उदात्त होता है: दधीचः, मधूचा।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610222,
    role = SutraRole.Apavada,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.CAU in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.1.222 accents the word with ${step.name}.")
    }
}
