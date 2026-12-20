package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.2 तत्पुरुषे तुल्यार्थतृतीयासप्तम्युपमानाव्ययद्वितीयाकृत्याः: in a tatpuruṣa a first member that means "like", stands in the third, seventh or second
 * case, names what is compared, or is an avyaya or a kṛtya keeps its own accent: श॒ङ्कु॒लाख॑ण्डः, तुल्य॑श्वेतः (Kāśikā). Which of these it is, the
 * speaker states.
 */
object TatpurusheTulyarthaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.2",
    text = "तत्पुरुषे तुल्यार्थतृतीयासप्तम्युपमानाव्ययद्वितीयाकृत्याः",
    hindiExplanation = "तत्पुरुष में तुल्यार्थक, तृतीयान्त, सप्तम्यन्त, उपमान, अव्यय, द्वितीयान्त और कृत्यान्त पूर्वपद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620002,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.TATPURUSHA_PRAKRTI in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.2 accents the word with ${step.name}.")
    }
}
