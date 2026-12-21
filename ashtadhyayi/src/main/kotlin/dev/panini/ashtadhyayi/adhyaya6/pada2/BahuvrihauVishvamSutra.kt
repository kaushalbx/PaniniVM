package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.106 बहुव्रीहौ विश्वं संज्ञायाम्: वि॒श्वदे॑वः, वि॒श्वय॑शाः; but विश्व॑देवः otherwise (Kāśikā). The sense is the speaker's to state.
 */
object BahuvrihauVishvamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.106",
    text = "बहुव्रीहौ विश्वं संज्ञायाम्",
    hindiExplanation = "नाम होने पर बहुव्रीहि में विश्व का अन्त उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620106,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.first == "विश्व" && (SamasaSense.SAMJNA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.purvanta, sutra), "6.2.106: the first member is accented on its last vowel (${s.first} + ${s.second}).")
    }
}
