package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.181 विभाषा भाषायाम्: in ordinary speech the accent of 6.1.180 is an option: प॒ञ्चभिः॑, प॒ञ्च॒भिः. */
object VibhashaBhashayamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.181", text = "विभाषा भाषायाम्",
    hindiExplanation = "भाषा में षट्, त्रि, चतुर् से झलादि विभक्ति होने पर उपोत्तम विकल्प से उदात्त होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610181,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.sup?.let { SvaraMark.SHAT_JHALADI in step.marks && !it.chandas } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.last - 1, sutra), "6.1.181 accents the word with ${step.name}.")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> = listOf(apply(state), DerivationChange(state, "6.1.181 is optional.", applied = false))
}
