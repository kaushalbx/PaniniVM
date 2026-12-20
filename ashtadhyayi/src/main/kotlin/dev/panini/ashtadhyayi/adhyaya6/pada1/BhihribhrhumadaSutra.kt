package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.192 भीह्रीभृहुमदजनधनदरिद्राजागरां प्रत्ययात् पूर्वं पिति: in these doubled roots the vowel before a pit लसार्वधातुक is udātta: बि॒भेति॑,
 * जि॒ह्रेति॑, बि॒भर्ति॑, जु॒होति॑, जा॒गर्ति॑; but ददा॑ति (Kāśikā).
 */
object BhihribhrhumadaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.192",
    text = "भीह्रीभृहुमदजनधनदरिद्राजागरां प्रत्ययात् पूर्वं पिति",
    hindiExplanation = "भी, ह्री, भृ, हु आदि अभ्यस्तों में पित् प्रत्यय से पूर्व उदात्त होता है: बिभेति, जुहोति, जागर्ति।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610192,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.BHYADI_PIT in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.1.192 accents the word with ${step.name}.")
    }
}
