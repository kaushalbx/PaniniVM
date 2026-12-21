package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.176 ह्रस्वनुड्भ्यां मतुप्: अ॒ग्नि॒मान्, वा॒यु॒मान्, क॒र्तृ॒मान्; but वसु॑मान्, whose stem is accented at the start (Kāśikā). The vārttikas add रे (रे॒वान्) and except त्रि.
 */
object HrasvanudbhyamMatupSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.176",
    text = "ह्रस्वनुड्भ्यां मतुप्",
    hindiExplanation = "ह्रस्वान्त अन्तोदात्त शब्द और नुट् के बाद मतुप् उदात्त होता है: अग्निमान्।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610176,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.HRASVA_MATUP in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.first, sutra), "6.1.176 accents the word with ${step.name}.")
    }
}
