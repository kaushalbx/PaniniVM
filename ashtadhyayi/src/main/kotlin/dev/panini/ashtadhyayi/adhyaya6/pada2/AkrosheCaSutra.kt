package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.158 आक्रोशे च: अ॒प॒चोऽयं जाल्मः (Kāśikā).
 */
object AkrosheCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.158",
    text = "आक्रोशे च",
    hindiExplanation = "गाली के अर्थ में भी नञ् से परे अच् और क प्रत्यय वाला पद अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620158,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.type == dev.panini.core.SamasaType.NAN_TATPURUSA && SamasaSense.ACKANTA in s.senses && SamasaSense.AKROSHA in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.158: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
