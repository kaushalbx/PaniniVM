package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.159 संज्ञायाम्: अ॒दे॒व॒द॒त्तः, no Devadatta he (Kāśikā).
 */
object SamjnayamAkrosheSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.159",
    text = "संज्ञायाम्",
    hindiExplanation = "गाली के अर्थ में नञ् से परे संज्ञा अन्तोदात्त होती है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620159,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.type == dev.panini.core.SamasaType.NAN_TATPURUSA && SamasaSense.SAMJNA in s.senses && SamasaSense.AKROSHA in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.159: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
