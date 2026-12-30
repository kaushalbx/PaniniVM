package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.184 नृ चान्यतरस्याम्: after नृ that is an option: नृभिः॑, नृ॒भिः; but न्रा. */
object NrCanyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.184", text = "नृ चान्यतरस्याम्",
    hindiExplanation = "नृ से परे झलादि विभक्ति विकल्प से उदात्त नहीं होती।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610184,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.sup?.let { it.stem == "नृ" && it.jhaladi } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.1.184 accents the word with ${step.name}.")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> = listOf(apply(state), DerivationChange(state, "6.1.184 is optional.", applied = false))
}
