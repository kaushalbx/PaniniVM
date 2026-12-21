package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.165 संज्ञायां मित्राजिनयोः: दे॒व॒मि॒त्रः, कृ॒ष्णा॒जि॒नः; but वि॒श्वामि॑त्रः of the seer (Kāśikā). The sense is the speaker's to state.
 */
object SamjnayamMitrajinayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.165",
    text = "संज्ञायां मित्राजिनयोः",
    hindiExplanation = "नाम होने पर बहुव्रीहि में मित्र और अजिन अन्त में उदात्त होते हैं, ऋषि के नाम को छोड़कर।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620165,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && (SamasaSense.SAMJNA in s.senses) && s.second in setOf("मित्र", "अजिन") && !(SamasaSense.RSHI in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.165: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
