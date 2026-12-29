package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.87 प्रस्थेऽवृद्धमकर्क्यादीनाम्: इन्द्र॑प्रस्थः, सुव॑र्णप्रस्थः; but दा॒क्षि॒प्र॒स्थः, क॒र्की॒प्र॒स्थः (Kāśikā).
 */
object PrasthevrddhamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.87",
    text = "प्रस्थेऽवृद्धमकर्क्यादीनाम्",
    hindiExplanation = "प्रस्थ से पहले, कर्की आदि को छोड़कर, अवृद्ध पद आद्युदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620087,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "प्रस्थ" && s.first.toVarnas().first { it is Svara } !in setOf(Svara.AA, Svara.AI, Svara.AU) && s.first !in setOf("कर्की", "मघी", "मकरी", "कर्कन्धू", "शमी", "करीर", "कटुक", "कुरल", "बदर")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.2.87: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
