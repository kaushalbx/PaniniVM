package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.86 लिङ्याशिष्यङ्: उपस्थेयम्, गमेम, वोचेम, विदेयम्, शकेयम्, रुहेयम्: the लिङ् is a sārvadhātuka too (3.4.117), and अङ् stands where शप् would. */
object LingyashishyangSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.86", text = "लिङ्याशिष्यङ्",
    hindiExplanation = "वेद में आशीर्वाद के लिङ् में अङ् होता है।",
    type = SutraType.APAVADA, chapter = 3, pada = 1, optional = false, kramaValue = 310086,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("3.1.68", "3.1.69", "3.1.73", "3.1.77", "3.1.81"),
), DerivationSutra {
    /** स्था, गा, गम्, वच्, विद्, शक्, रुह्: the roots the Kāśikā gives it for. */
    fun names(id: String) = id in setOf("01.1077", "01.1137", "02.0058", "06.0168", "02.0059", "05.0017", "01.0995")

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.ASHIR_ANG) && context.says(DerivationalEnvironment.CHANDAS) &&
        context.effectiveContext.rupa.lakara == dev.panini.core.Lakara.LING && context.terms.last().sourceTingAffix != null && context.allEffectiveTerms.none { it.upadesha == "अङ्" }

    override fun apply(context: DerivationState) = DerivationChange(context.insertBeforeTingOrLingAugment(DerivationTerm("ang", "अङ्", TermKind.PRATYAYA, upadesha = "अङ्",
        createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)), "3.1.86 gives अङ् before the लिङ् of a Vedic blessing.")
}
