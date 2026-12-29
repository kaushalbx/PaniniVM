package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.12 द्विगौ प्रमाणे: प्राच्य॑सप्तशमः (Kāśikā).
 */
object DvigauPramaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.12",
    text = "द्विगौ प्रमाणे",
    hindiExplanation = "प्रमाणवाची समास में द्विगु से पहले का पद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620012,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && SamasaSense.DVIGU_UTTARAPADA in s.senses && SamasaSense.PRAMANA in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.12: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
