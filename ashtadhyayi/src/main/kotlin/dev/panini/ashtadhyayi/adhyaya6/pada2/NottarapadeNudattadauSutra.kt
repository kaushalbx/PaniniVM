package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.142 नोत्तरपदेऽनुदात्तादावपृथिवीरुद्रपूषमन्थिषु: 6.2.141 does not hold where the last member begins with an anudātta, so the compound is accented at its end
 * (6.1.223): इ॒न्द्रा॒ग्नी, इ॒न्द्र॒वा॒यू; but द्यावा॑पृथि॒व्यौ, सोमा॑रु॒द्रौ, इन्द्रा॑पू॒षणौ॑, शु॒क्राम॒न्थिनौ॑ (Kāśikā).
 */
object NottarapadeNudattadauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.142",
    text = "नोत्तरपदेऽनुदात्तादावपृथिवीरुद्रपूषमन्थिषु",
    hindiExplanation = "अनुदात्तादि उत्तरपद परे रहते देवताद्वन्द्व में दोनों पद अपना स्वर नहीं रखते, पृथिवी, रुद्र, पूषन् और मन्थिन् को छोड़कर: इन्द्राग्नी।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620142,
    role = SutraRole.Nishedha,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private val kept = setOf("पृथिवी", "रुद्र", "पूषन्", "मन्थिन्")

    private fun governs(s: SamasaSvara) = s.dvandva && SamasaSense.DEVATA in s.senses && s.second !in kept && s.secondAccents.isNotEmpty() && s.uttaradi !in s.secondAccents

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, "6.1.223"), "6.2.142: the members do not keep their accents (${s.first} + ${s.second}).")
    }
}
