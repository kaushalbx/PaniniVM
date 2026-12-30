package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.53 तदशिष्यं संज्ञाप्रमाणत्वात्: that need not be taught, for the names themselves have their gender and number: पञ्चालाः, वरणाः like आपः, दाराः. */
object TadAshishyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.53", text = "तदशिष्यं संज्ञाप्रमाणत्वात्",
    hindiExplanation = "वह कहना आवश्यक नहीं, संज्ञा ही प्रमाण है।",
    type = SutraType.PARIBHASHA, chapter = 1, pada = 2, optional = false, kramaValue = 120053,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** So a name may be declined in the gender and number the speaker gives it, without 1.2.51. */
    fun givenByName(linga: Linga, vacana: Vacana) = linga to vacana

    /** 1.2.51 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.53 acts through 1.2.51.")
}
