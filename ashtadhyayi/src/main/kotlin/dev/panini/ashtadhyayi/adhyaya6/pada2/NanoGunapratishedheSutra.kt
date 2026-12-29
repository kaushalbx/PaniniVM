package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.155 नञो गुणप्रतिषेधे सम्पाद्यर्हहितालमर्थास्तद्धिताः: अ॒व॒त्सी॒यः, अ॒च्छै॒दि॒कः (Kāśikā).
 */
object NanoGunapratishedheSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.155",
    text = "नञो गुणप्रतिषेधे सम्पाद्यर्हहितालमर्थास्तद्धिताः",
    hindiExplanation = "गुण के निषेध में नञ् से परे सम्पादि, अर्ह, हित और अलम् अर्थ वाला तद्धितान्त अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620155,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.type == dev.panini.core.SamasaType.NAN_TATPURUSA && SamasaSense.GUNAPRATISHEDHA in s.senses && SamasaSense.SAMPADYARHAHITALAM in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.155: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
