package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.3.18 व्योर्लघुप्रयत्नतरः शाकटायनस्य: in the view of Śākaṭāyana the final य् or व् of a word after अ or आ is said with a lighter effort and is not dropped: कयास्ते, अस्मायुद्धर. */
object VyorLaghuprayatnatarahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.18", text = "व्योर्लघुप्रयत्नतरः शाकटायनस्य",
    hindiExplanation = "शाकटायन के मत में पदान्त य्, व् लघुप्रयत्नतर होते हैं।",
    type = SutraType.VIBHASHA, chapter = 8, pada = 3, optional = false, kramaValue = 830018,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The speaker follows Śākaṭāyana, so that 8.3.19 does not drop the sound. */
    fun governs(context: DerivationState) = context.says(DerivationalEnvironment.SHAKATAYANA_MATA)

    /** 8.3.19 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "8.3.18 acts through 8.3.19.")
}
