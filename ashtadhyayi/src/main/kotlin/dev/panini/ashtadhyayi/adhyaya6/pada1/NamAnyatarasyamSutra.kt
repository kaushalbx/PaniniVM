package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.177 नामन्यतरस्याम्: after an antodātta stem with a short final, नाम् is optionally udātta: अ॒ग्नी॒नाम् or अ॒ग्नीना॑म् (Kāśikā).
 */
object NamAnyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.177",
    text = "नामन्यतरस्याम्",
    hindiExplanation = "ह्रस्वान्त अन्तोदात्त शब्द से परे नाम् विकल्प से उदात्त होता है: अग्नीनाम्।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610177,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.NAM in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.first, sutra), "6.1.177 accents the word with ${step.name}.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val step = requireNotNull(state.context.svaraStep)
        return listOf(step.first, step.before).distinct().map { DerivationChange(state.placeSvara(it, sutra), "6.1.177 accents vowel ${it + 1} with ${step.name}.") }
    }

    override val hasAlternatives = true
}
