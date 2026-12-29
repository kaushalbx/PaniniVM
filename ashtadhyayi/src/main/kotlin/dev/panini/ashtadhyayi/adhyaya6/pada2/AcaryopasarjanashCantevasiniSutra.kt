package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.104 आचार्योपसर्जनश्चान्तेवासिनि: पू॒र्वपा॑णिनीयाः; but पू॒र्व॒शि॒ष्याः (Kāśikā).
 */
object AcaryopasarjanashCantevasiniSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.104",
    text = "आचार्योपसर्जनश्चान्तेवासिनि",
    hindiExplanation = "आचार्य के नाम से कहे गये शिष्यों से पहले दिशावाची शब्द अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620104,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.first in SamasaSvara.dikshabdas && SamasaSense.ANTEVASIN in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.purvanta, sutra), "6.2.104: the first member is accented at its end (${s.first} + ${s.second}).")
    }
}
