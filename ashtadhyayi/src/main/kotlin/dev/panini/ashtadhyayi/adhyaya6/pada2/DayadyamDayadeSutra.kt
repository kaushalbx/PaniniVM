package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.5 दायाद्यं दायादे: वि॒द्यादा॑यादः, धन॑दायादः (Kāśikā). The sense is the speaker's to state.
 */
object DayadyamDayadeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.5",
    text = "दायाद्यं दायादे",
    hindiExplanation = "दायाद से पहले उत्तराधिकार की वस्तु का नाम अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620005,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "दायाद" && (SamasaSense.DAYADYA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.5: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
