package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.22 पूर्वे भूतपूर्वे: आ॒ढ्यपू॑र्वः; but प॒र॒म॒पू॒र्वः (Kāśikā). The sense is the speaker's to state.
 */
object PurveBhutapurveSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.22",
    text = "पूर्वे भूतपूर्वे",
    hindiExplanation = "“पहले ऐसा था” अर्थ में पूर्व से पहले का पद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620022,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "पूर्व" && (SamasaSense.BHUTAPURVA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.22: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
