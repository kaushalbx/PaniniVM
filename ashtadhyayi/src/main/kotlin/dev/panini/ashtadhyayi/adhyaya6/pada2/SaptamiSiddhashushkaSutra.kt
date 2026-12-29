package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.32 सप्तमी सिद्धशुष्कपक्वबन्धेष्वकालात्: सां॒का॒श्यसि॑द्धः, नि॒धन॑शुष्कः (Kāśikā).
 */
object SaptamiSiddhashushkaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.32",
    text = "सप्तमी सिद्धशुष्कपक्वबन्धेष्वकालात्",
    hindiExplanation = "सिद्ध, शुष्क, पक्व और बन्ध से पहले, कालवाची को छोड़कर, सप्तम्यन्त पद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620032,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.purvapada == "SAPTAMI" && s.second in setOf("सिद्ध", "शुष्क", "पक्व", "बन्ध") && !(SamasaSense.KALA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.32: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
