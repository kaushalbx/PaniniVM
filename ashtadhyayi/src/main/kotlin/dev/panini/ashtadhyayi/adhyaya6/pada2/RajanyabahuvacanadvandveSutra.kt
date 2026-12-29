package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.34 राजन्यबहुवचनद्वन्द्वेऽन्धकवृष्णिषु: शिनि॑वासुदेवाः, चै॒त्र॒करो॑धकाः (Kāśikā).
 */
object RajanyabahuvacanadvandveSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.34",
    text = "राजन्यबहुवचनद्वन्द्वेऽन्धकवृष्णिषु",
    hindiExplanation = "अन्धक और वृष्णि के राजन्यों के बहुवचनान्त द्वन्द्व में पूर्वपद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620034,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.dvandva && SamasaSense.ANDHAKAVRSHNI in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.34: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
