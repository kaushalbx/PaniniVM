package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.141 देवताद्वन्द्वे च: in a dvandva of gods both members keep their accents together: इन्द्रा॒सोमौ॑, इन्द्रा॒वरु॑णौ, इन्द्रा॒बृह॒स्पती॑ with three; but प्ल॒क्ष॒न्य॒ग्रो॒धौ
 * (Kāśikā). The speaker states that gods are meant.
 */
object DevatadvandveCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.141",
    text = "देवताद्वन्द्वे च",
    hindiExplanation = "देवतावाची शब्दों के द्वन्द्व में दोनों पद एक साथ अपना स्वर रखते हैं: इन्द्रासोमौ, इन्द्रावरुणौ।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620141,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara) = s.dvandva && SamasaSense.DEVATA in s.senses && s.secondAccents.isNotEmpty()

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvaras(s.firstAccents + s.secondAccents, sutra), "6.2.141: both members keep their accents (${s.first} + ${s.second}).")
    }
}
