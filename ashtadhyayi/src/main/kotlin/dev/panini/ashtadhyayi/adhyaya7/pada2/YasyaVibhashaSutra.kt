package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.15 यस्य विभाषा: विधूतः (7.2.44), गूढः, वृद्धः (7.2.56), इष्टः, सोढः (7.2.48). */
object YasyaVibhashaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.15", text = "यस्य विभाषा",
    hindiExplanation = "जिस धातु को कहीं विकल्प से इट् कहा गया है, उससे पर निष्ठा को इट् नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 2, optional = false, kramaValue = 720015,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    // 7.2.48: इष्, सह्, लुभ्, रिष् and their like; रुष् keeps the option of 7.2.28.
    private val ishadi = setOf("06.0078", "01.0988", "04.0023", "04.0153", "01.0790", "04.0144")

    fun forbids(dhatu: DerivationTerm) = optionalItRoot(dhatu) || dhatu.sourceDhatuId in ishadi

    /** 7.2.35 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.2.15 acts through 7.2.35.")
}
