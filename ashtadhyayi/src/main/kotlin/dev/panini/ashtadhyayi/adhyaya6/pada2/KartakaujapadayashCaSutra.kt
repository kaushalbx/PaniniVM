package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.37 कार्तकौजपादयश्च: का॒र्तकौ॑जपौ, क॒ठका॑लापाः, स्त्रीकु॑मारम् (Kāśikā).
 */
object KartakaujapadayashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.37",
    text = "कार्तकौजपादयश्च",
    hindiExplanation = "कार्तकौजप आदि द्वन्द्वों में पूर्वपद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620037,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    /** The gaṇa as the Kāśikā gives it. */
    internal val gana = setOf(
        "कार्त" to "कौजप", "सावर्णि" to "माण्डूकेय", "अवन्ति" to "अश्मक", "पैल" to "श्यापर्णेय",
        "कपि" to "श्यापर्णेय", "शैतिकाक्ष" to "पाञ्चालेय", "कटुक" to "वार्चलेय", "शाकल" to "शुनक",
        "शाकल" to "शणक", "शुनक" to "धात्रेय", "शणक" to "बाभ्रव", "आर्चाभिन्" to "मौद्गल",
        "कुन्ति" to "सुराष्ट्र", "चिन्ति" to "सुराष्ट्र", "तण्ड" to "वतण्ड", "गर्ग" to "वत्स",
        "अविमत्त" to "कामविद्ध", "बाभ्रव" to "शालङ्कायन", "बाभ्रव" to "दानच्युत", "कठ" to "कालाप",
        "कठ" to "कौथुम", "कौथुम" to "लौकाक्ष", "स्त्री" to "कुमार", "मौद" to "पैप्पलाद",
        "वत्स" to "जरत्", "सौश्रुत" to "पार्थव", "जरा" to "मृत्यु", "याज्या" to "अनुवाक्या",
    )

    private fun governs(s: SamasaSvara): Boolean =
        s.dvandva && s.first to s.second in gana

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.37: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
