package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.122 कंसमन्थशूर्पपाय्यकाण्डं द्विगौ: द्वि॒कंसः॑, त्रि॒शूर्पः॑ (Kāśikā).
 */
object KamsamanthashurpaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.122",
    text = "कंसमन्थशूर्पपाय्यकाण्डं द्विगौ",
    hindiExplanation = "द्विगु में कंस, मन्थ, शूर्प, पाय्य और काण्ड आदि में उदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620122,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.dvigu && s.second in setOf("कंस", "मन्थ", "शूर्प", "पाय्य", "काण्ड")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.122: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
