package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.28 विभाषा दिक्समासे बहुव्रीहौ: in a bahuvrīhi of the quarters that is an option: उत्तरपूर्वस्यै, उत्तरपूर्वायै. */
object VibhashaDiksamaseSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.28", text = "विभाषा दिक्समासे बहुव्रीहौ",
    hindiExplanation = "दिशाओं के बहुव्रीहि में विकल्प से।",
    type = SutraType.VIBHASHA, chapter = 1, pada = 1, optional = true, kramaValue = 110028,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun site(context: DerivationState) = context.terms.firstOrNull { context.effectiveContext.samasaType == SamasaType.BAHUVRIHI && context.says(DerivationalEnvironment.DIK_SAMASA) && it.endsInSarvadi() }?.takeIf { !context.hasSamjna(it, Samjna.SARVANAMA) }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.withSamjnas(setOf(SamjnaAssignment(requireNotNull(site(context)).id, Samjna.SARVANAMA))), "1.1.28 names the stem a sarvanāma.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "1.1.28 declined.", applied = false))
}
