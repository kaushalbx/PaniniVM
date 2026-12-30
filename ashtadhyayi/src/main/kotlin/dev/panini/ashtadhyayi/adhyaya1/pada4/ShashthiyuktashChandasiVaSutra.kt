package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.9 षष्ठीयुक्तश्छन्दसि वा: पति with a genitive is घि as an option in the Veda: क्षेत्रस्य पतिना, कुलुञ्चानां पतये, पत्ये. */
object ShashthiyuktashChandasiVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.4.9", text = "षष्ठीयुक्तश्छन्दसि वा",
    hindiExplanation = "वेद में षष्ठ्यन्त से युक्त पति की घि संज्ञा विकल्प से होती है।",
    type = SutraType.VIBHASHA, chapter = 1, pada = 4, optional = true, kramaValue = 140009,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun site(context: DerivationState) = context.terms.firstOrNull { it.kind == TermKind.PRATIPADIKA && PatihSamasaEvaSutra.excludes(it) && context.says(DerivationalEnvironment.CHANDAS) &&
        context.says(DerivationalEnvironment.SHASHTHI_YUKTA) && !context.hasSamjna(it, Samjna.GHI) }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.withSamjnas(setOf(SamjnaAssignment(requireNotNull(site(context)).id, Samjna.GHI))), "1.4.9 names पति a घि.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "1.4.9 declined.", applied = false))
}
