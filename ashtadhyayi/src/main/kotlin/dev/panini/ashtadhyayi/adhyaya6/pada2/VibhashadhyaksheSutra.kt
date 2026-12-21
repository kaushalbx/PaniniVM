package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.67 विभाषाध्यक्षे: गवा॑ध्यक्षः, ग॒वा॒ध्य॒क्षः; अश्वा॑ध्यक्षः (Kāśikā).
 */
object VibhashadhyaksheSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.67",
    text = "विभाषाध्यक्षे",
    hindiExplanation = "अध्यक्ष से पहले पूर्वपद का आदि विकल्प से उदात्त होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620067,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "अध्यक्ष"

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(0, sutra), "6.2.67: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.67 is optional.", applied = false))
}
