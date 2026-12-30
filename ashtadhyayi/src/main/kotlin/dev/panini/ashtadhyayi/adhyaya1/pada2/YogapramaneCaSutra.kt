package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.55 योगप्रमाणे च तदभावेऽदर्शनं स्यात्: if the relation were what makes it right, the name would be lost with it; but it is not. */
object YogapramaneCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.55", text = "योगप्रमाणे च तदभावेऽदर्शनं स्यात्",
    hindiExplanation = "सम्बन्ध ही प्रमाण हो तो उसके अभाव में शब्द न रहे।",
    type = SutraType.PARIBHASHA, chapter = 1, pada = 2, optional = false, kramaValue = 120055,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The name goes on when the relation is gone. */
    val staysWithoutRelation = true

    /** 1.2.51 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.55 acts through 1.2.51.")
}
