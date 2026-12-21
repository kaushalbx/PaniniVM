package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.46 कर्मधारयेऽनिष्ठा: श्रेणि॑कृताः, पू॒गकृ॑ताः; but कृ॒ता॒कृ॒तम् (Kāśikā). The sense is the speaker's to state.
 */
object KarmadharayeNishthaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.46",
    text = "कर्मधारयेऽनिष्ठा",
    hindiExplanation = "कर्मधारय में क्तान्त से पहले का, स्वयं क्तान्त न हो ऐसा पद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620046,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.karmadharaya && (SamasaSense.KTANTA in s.senses) && !(SamasaSense.NISHTHANTA_PURVA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.46: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
