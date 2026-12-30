package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.44 न वेति विभाषा: विभाषा is a prohibition and then an option, so that it covers what was taught and what was not: शुशाव, शिश्वाय (6.1.30). */
object NaVetiVibhashaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.44", text = "न वेति विभाषा",
    hindiExplanation = "निषेध और विकल्प दोनों विभाषा कहलाते हैं।",
    type = SutraType.SAMJNA, chapter = 1, pada = 1, optional = false, kramaValue = 110044,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun names(type: SutraType) = type == SutraType.VIBHASHA || type == SutraType.ANYATARASYAM

    /** Both ways are right. */
    fun ways(given: Boolean) = setOf(given, !given)

    /** 6.1.30, 2.4.50 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.1.44 acts through 6.1.30, 2.4.50.")
}
