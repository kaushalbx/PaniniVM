package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.59 द्विर्वचनेऽचि: before a vowel that causes doubling, a substitute counts as its original while the doubling is done: पपतुः, जग्मतुः, आटिटत्, निनाय. */
object DvirvacaneAciSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.59", text = "द्विर्वचनेऽचि",
    hindiExplanation = "द्विर्वचन के निमित्त अच् परे होने पर अजादेश द्विर्वचन में ही स्थानिवत् होता है।",
    type = SutraType.ATIDESHA, chapter = 1, pada = 1, optional = false, kramaValue = 110059,
    role = SutraRole.Atidesha, action = SutraAction.ATIDESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** A dropped vowel or णि is still there to be doubled. */
    fun counts(context: DerivationState, lopa: String) = lopa in context.appliedSutras

    /** 6.1.2, 6.1.8, 6.1.11 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.1.59 acts through 6.1.2, 6.1.8, 6.1.11.")
}
