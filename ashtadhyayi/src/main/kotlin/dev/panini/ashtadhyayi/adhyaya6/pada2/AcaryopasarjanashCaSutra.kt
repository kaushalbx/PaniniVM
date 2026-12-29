package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.36 आचार्योपसर्जनश्चान्तेवासी: आ॒पि॒श॒लपा॑णिनीयाः, पा॒णि॒नीय॑रौढीयाः (Kāśikā).
 */
object AcaryopasarjanashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.36",
    text = "आचार्योपसर्जनश्चान्तेवासी",
    hindiExplanation = "आचार्य के नाम से कहे गये शिष्यों के द्वन्द्व में पूर्वपद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620036,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.dvandva && SamasaSense.ANTEVASIN in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.36: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
