package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.56 प्रधानप्रत्ययार्थवचनमर्थस्यान्यप्रमाणत्वात्: nor that the chief member, or the affix, gives the meaning, for meaning is known from usage: राजपुरुषमानय. */
object PradhanapratyayarthavacanamSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.56", text = "प्रधानप्रत्ययार्थवचनमर्थस्यान्यप्रमाणत्वात्",
    hindiExplanation = "प्रधान और प्रत्यय का अर्थ कहना आवश्यक नहीं, अर्थ लोक से सिद्ध है।",
    type = SutraType.PARIBHASHA, chapter = 1, pada = 2, optional = false, kramaValue = 120056,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** Whence the meaning of a word is known: the speaker states it. */
    val authority = "लोकः"

    /** 1.2.51 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.56 acts through 1.2.51.")
}
