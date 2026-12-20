package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.168 सावेकाचस्तृतीयादिर्विभक्तिः: after a stem that has one vowel before सु (7.3) the endings from the third case on are udātta: वा॒चा,
 * वा॒ग्भ्याम्, वा॒ग्भिः; but वाचौ॑, वाचः॑, राज्ञा॑ (Kāśikā). 6.1.182 keeps out गो, श्वन्, stems ending in अवर्ण before सुँ (येभ्यः॑), राज्, क्रुञ्च् and कृत्.
 */
object SavEkacasTrtiyadirVibhaktihSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.168",
    text = "सावेकाचस्तृतीयादिर्विभक्तिः",
    hindiExplanation = "सप्तमी बहुवचन सु में एकाच् शब्द से परे तृतीयादि विभक्ति उदात्त होती है: वाचा, वाग्भिः।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610168,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.EKAC_VIBHAKTI in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.first, sutra), "6.1.168 accents the word with ${step.name}.")
    }
}
