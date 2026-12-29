package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.61 क्ते नित्यार्थे: नित्य॑प्रहसितः, नि॒त्य॒प्र॒ह॒सि॒तः (Kāśikā).
 */
object KteNityartheSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.61",
    text = "क्ते नित्यार्थे",
    hindiExplanation = "नित्य अर्थ वाले समास में क्तान्त से पहले का पद विकल्प से अपना स्वर रखता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620061,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && SamasaSense.KTANTA in s.senses && SamasaSense.NITYA_ARTHA in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.61: the first member keeps its accent (${s.first} + ${s.second}).")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.61 is optional.", applied = false))
}
