package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.213 यतोऽनावः: a word of two vowels in यत् is accented on its first: चेय॑म्, जेय॑म्; but चि॒की॒र्ष्य॑म्. An apavāda of 6.1.185 (Kāśikā).
 */
object YatoNavahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.213",
    text = "यतोऽनावः",
    hindiExplanation = "यत् प्रत्ययान्त द्व्यच् शब्द का आदि उदात्त होता है: चेयम्, जेयम्।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610213,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.DVYAC_YAT in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.213 accents the word with ${step.name}.")
    }
}
