package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.97 द्विगौ क्रतौ: ग॒र्गत्रि॑रात्रः, च॒र॒कत्रि॑रात्रः (Kāśikā).
 */
object DvigauKratauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.97",
    text = "द्विगौ क्रतौ",
    hindiExplanation = "क्रतु के नाम में द्विगु से पहले का पद अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620097,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && SamasaSense.DVIGU_UTTARAPADA in s.senses && SamasaSense.KRATU in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.purvanta, sutra), "6.2.97: the first member is accented at its end (${s.first} + ${s.second}).")
    }
}
