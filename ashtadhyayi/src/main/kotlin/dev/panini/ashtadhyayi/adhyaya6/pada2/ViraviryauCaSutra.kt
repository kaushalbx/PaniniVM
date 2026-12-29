package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.120 वीरवीर्यौ च: सु॒वीरः॑, सु॒वीर्य॑स्य (Kāśikā).
 */
object ViraviryauCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.120",
    text = "वीरवीर्यौ च",
    hindiExplanation = "वेद में सु से परे वीर और वीर्य आद्युदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620120,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.first == "सु" && SamasaSense.CHANDASI in s.senses && s.second in setOf("वीर", "वीर्य")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.120: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
