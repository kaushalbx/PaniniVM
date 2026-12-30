package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.30 तृतीयासमासे: nor in a compound with the third case: मासपूर्वाय, संवत्सरपूर्वाय. */
object TrtiyasamaseSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.30", text = "तृतीयासमासे",
    hindiExplanation = "तृतीयासमास में भी नहीं।",
    type = SutraType.NISHEDHA, chapter = 1, pada = 1, optional = false, kramaValue = 110030,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun bars(context: DerivationState) = context.says(DerivationalEnvironment.TRTIYA_SAMASA)

    /** 1.1.27 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.1.30 acts through 1.1.27.")
}
