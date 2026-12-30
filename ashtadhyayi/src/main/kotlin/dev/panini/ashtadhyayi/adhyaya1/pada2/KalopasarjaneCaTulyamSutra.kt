package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.57 कालोपसर्जने च तुल्यम्: and the same holds of what today is, and of what is subordinate. */
object KalopasarjaneCaTulyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.57", text = "कालोपसर्जने च तुल्यम्",
    hindiExplanation = "काल और उपसर्जन की परिभाषा भी वैसी ही है।",
    type = SutraType.PARIBHASHA, chapter = 1, pada = 2, optional = false, kramaValue = 120057,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** So 3.2.110, 3.2.111 and 3.3.15 take from the speaker whether a thing was today. */
    val authority = PradhanapratyayarthavacanamSutra.authority

    /** 1.2.51 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.57 acts through 1.2.51.")
}
