package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.89 अमहन्नवं नगरेऽनुदीचाम्: सुह्म॑नगरम्, पुण्ड्र॑नगरम्; but म॒हा॒न॒ग॒रम्, न॒दी॒न॒ग॒रम् (Kāśikā). The sense is the speaker's to state.
 */
object AmahannavamNagareSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.89",
    text = "अमहन्नवं नगरेऽनुदीचाम्",
    hindiExplanation = "नगर से पहले महत् और नव को छोड़ अन्य पद आदि में उदात्त होता है, उत्तर के नगरों को छोड़कर।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620089,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "नगर" && s.first !in setOf("महत्", "नव") && !(SamasaSense.UDICYA_NAGARA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(0, sutra), "6.2.89: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
