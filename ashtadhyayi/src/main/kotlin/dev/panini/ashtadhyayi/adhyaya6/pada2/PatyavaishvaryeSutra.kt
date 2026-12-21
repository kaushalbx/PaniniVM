package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.18 पत्यावैश्वर्ये: गृ॒हप॑तिः, सेना॑पतिः, नर॑पतिः; but वृ॒ष॒ली॒प॒तिः "husband of" (Kāśikā). The sense is the speaker's to state.
 */
object PatyavaishvaryeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.18",
    text = "पत्यावैश्वर्ये",
    hindiExplanation = "अधिकार के अर्थ में पति से पहले का पद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620018,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "पति" && s.first != "भुवन" && (SamasaSense.AISHVARYA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.18: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
