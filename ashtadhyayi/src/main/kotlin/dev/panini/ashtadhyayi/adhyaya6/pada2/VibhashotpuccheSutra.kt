package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.196 विभाषोत्पुच्छे: उ॒त्पु॒च्छः, उत्पु॑च्छः (Kāśikā).
 */
object VibhashotpuccheSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.196",
    text = "विभाषोत्पुच्छे",
    hindiExplanation = "तत्पुरुष उत्पुच्छ विकल्प से अन्तोदात्त होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620196,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.first in setOf("उद्", "उत्") && s.second == "पुच्छ"

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.196: the compound is accented at its end (${s.first} + ${s.second}).")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.196 is optional.", applied = false))
}
