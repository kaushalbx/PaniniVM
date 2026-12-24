package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.187 आदिः सिचोऽन्यतरस्याम्: a stem in सिच् is optionally accented on its first vowel: मा हि कार्ष्टा॑म् or का॒र्ष्टाम्, मा हि लावि॑ष्टाम् or ला॒विष्टा॑म्. Without that,
 * सिच् being चित्, its इट् is udātta, and without इट् the ending, a पित् one too by the vārttika: का॒र्षम्, कार्ष॑म् (Kāśikā).
 */
object AdihSicoNyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.187",
    text = "आदिः सिचोऽन्यतरस्याम्",
    hindiExplanation = "सिजन्त का आदि विकल्प से उदात्त होता है: मा हि कार्ष्टाम्, मा हि लाविष्टाम्।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610187,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.SIJANTA in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.187 accents the word with ${step.name}.")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val step = requireNotNull(state.context.svaraStep)
        return listOf(step.start, step.first).distinct().map { DerivationChange(state.placeSvara(it, sutra), "6.1.187 accents vowel ${it + 1} with ${step.name}.") }
    }
}
