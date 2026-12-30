package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.87 कर्मवत् कर्मणा तुल्यक्रियः: भिद्यते काष्ठं स्वयमेव, अभेदि काष्ठं स्वयमेव, कारिष्यते कटः स्वयमेव. */
object KarmavatKarmanaTulyakriyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.87", text = "कर्मवत् कर्मणा तुल्यक्रियः",
    hindiExplanation = "कर्म ही कर्ता बने तो वह कर्मवत् होता है: यक्, आत्मनेपद, चिण्।",
    type = SutraType.ATIDESHA, chapter = 3, pada = 1, optional = false, kramaValue = 310087,
    role = SutraRole.Atidesha, action = SutraAction.ATIDESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("3.1.67", "3.1.68", "3.1.43", "3.1.90"),
), DerivationSutra {
    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.terms.last().sourceTingAffix != null && context.says(DerivationalEnvironment.KARMAKARTR)

    override fun apply(context: DerivationState) = DerivationChange(context.retaining(sutra), "3.1.87: the agent, which was the object, is treated as the object: यक्, ātmanepada and चिण् come.")
}
