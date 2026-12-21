package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.58 आर्यो ब्राह्मणकुमारयोः: आ॒र्य॑ब्राह्मणः, आ॒र्य॒ब्रा॒ह्म॒णः (Kāśikā).
 */
object AryoBrahmanakumarayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.58",
    text = "आर्यो ब्राह्मणकुमारयोः",
    hindiExplanation = "ब्राह्मण और कुमार से पहले आर्य विकल्प से अपना स्वर रखता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620058,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.karmadharaya && s.first == "आर्य" && s.second in setOf("ब्राह्मण", "कुमार")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.58: the first member keeps its accent (${s.first} + ${s.second}).")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.58 is optional.", applied = false))
}
