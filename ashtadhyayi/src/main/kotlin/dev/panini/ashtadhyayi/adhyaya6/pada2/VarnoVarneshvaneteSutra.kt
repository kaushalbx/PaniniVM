package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.3 वर्णो वर्णेष्वनेते: कृ॒ष्णसा॑रङ्गः, लोहि॑तकल्माषः; but कृ॒ष्णै॒तः (Kāśikā). The sense is the speaker's to state.
 */
object VarnoVarneshvaneteSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.3",
    text = "वर्णो वर्णेष्वनेते",
    hindiExplanation = "रंगवाची पूर्वपद दूसरे रंगवाची शब्द से पहले अपना स्वर रखता है, एत को छोड़कर।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620003,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && (SamasaSense.VARNA in s.senses) && s.second != "एत"

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.3: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
