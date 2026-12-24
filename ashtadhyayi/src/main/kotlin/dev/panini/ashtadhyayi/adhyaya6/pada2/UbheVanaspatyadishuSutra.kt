package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.140 उभे वनस्पत्यादिषु युगपत्: in वनस्पति and the rest both members keep their accents together: वन॒स्पतिः॑, बृह॒स्पतिः॑, शची॒पतिः॑, तनू॒नपा॑त्, नरा॒शंसः॑, शुनः॒शेपः॑,
 * शण्डा॒मर्कौ॑ (Kāśikā).
 */
object UbheVanaspatyadishuSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.140",
    text = "उभे वनस्पत्यादिषु युगपत्",
    hindiExplanation = "वनस्पति आदि समासों में दोनों पद एक साथ अपना स्वर रखते हैं: वनस्पतिः, बृहस्पतिः।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620140,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    /** The gaṇa as the Kāśikā gives it. */
    private val gana = setOf("वन" to "पति", "बृहत्" to "पति", "शची" to "पति", "तनू" to "नपात्", "नर" to "शंस", "शुनः" to "शेप", "शण्ड" to "मर्क", "तृष्णा" to "वरूत्री",
        "बम्ब" to "विश्ववयस्", "मर्" to "मृत्यु")

    private fun governs(s: SamasaSvara) = s.first to s.second in gana && s.secondAccents.isNotEmpty()

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvaras(s.firstAccents + s.secondAccents, sutra), "6.2.140: both members keep their accents (${s.first} + ${s.second}).")
    }
}
