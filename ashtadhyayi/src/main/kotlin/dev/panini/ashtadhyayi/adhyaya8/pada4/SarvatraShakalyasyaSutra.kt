package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.4.51 सर्वत्र शाकल्यस्य: in the view of Śākalya nothing is doubled anywhere: अर्कः, ब्रह्मा. */
object SarvatraShakalyasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.51", text = "सर्वत्र शाकल्यस्य",
    hindiExplanation = "शाकल्य के मत में कहीं भी द्वित्व नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 8, pada = 4, optional = false, kramaValue = 840051,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun bars(context: DerivationState) = context.says(DerivationalEnvironment.SHAKALYA_MATA)

    /** 8.4.46, 8.4.47 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "8.4.51 acts through 8.4.46, 8.4.47.")
}
