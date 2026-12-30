package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.90 कुषिरजोः प्राचां श्यन् परस्मैपदं च: कुष्यति पादः स्वयमेव, रज्यति वस्त्रं स्वयमेव; others कुष्यते, रज्यते. In लिट्, लिङ् and before स्य it does not hold: चुकुषे, रङ्क्ष्यते. */
object KushirajohPracamShyanSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.90", text = "कुषिरजोः प्राचां श्यन् परस्मैपदं च",
    hindiExplanation = "पूर्वी आचार्यों के मत में कुष्, रञ्ज् से कर्मकर्ता में श्यन् और परस्मैपद होते हैं।",
    type = SutraType.NITYA, chapter = 3, pada = 1, optional = false, kramaValue = 310090,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("3.1.68", "3.1.81"),
), DerivationSutra {
    fun names(id: String) = id in setOf("09.0054", "01.1154")

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.KARMAKARTR) && context.effectiveContext.rupa.prayoga == Prayoga.KARTARI &&
        context.effectiveContext.rupa.pada == PadaType.PARASMAIPADA && !context.hasArdhadhatukaTing() && context.terms.last().sourceTingAffix != null &&
        context.terms.any { it.kind == TermKind.DHATU && names(it.sourceDhatuId.orEmpty()) } && context.allEffectiveTerms.none { it.upadesha in setOf("श्यन्", "शप्", "श्ना") }

    override fun apply(context: DerivationState) = DerivationChange(context.copy(terms = context.terms.map { if (it.kind == TermKind.DHATU) it.copy(gana = DhatuGana.DIVADI) else it }).insertBeforeTingOrLingAugment(DerivationTerm("shyan", "श्यन्", TermKind.PRATYAYA, upadesha = "श्यन्",
        createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)), "3.1.90 gives श्यन्, and the parasmaipada, in the view of the eastern teachers.")
}
