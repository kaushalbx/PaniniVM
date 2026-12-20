package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.193 लिति: the vowel before a लित् affix is udātta: चि॒कीर्ष॑कः, जि॒हीर्ष॑कः (Kāśikā), so च॒कार॑ before णल् and कर॑णम् with ल्युट्.
 */
object LitiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.193",
    text = "लिति",
    hindiExplanation = "लित् प्रत्यय से पूर्व उदात्त होता है: चिकीर्षकः, कारकः, करणम्।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610193,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.LIT in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.1.193 accents the word with ${step.name}.")
    }
}
