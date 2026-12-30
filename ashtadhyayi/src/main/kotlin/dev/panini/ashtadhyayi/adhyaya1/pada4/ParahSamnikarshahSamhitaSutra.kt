package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.109 परः संनिकर्षः संहिता: sounds as close as can be, half a mora apart, are संहिता: दध्यत्र. */
object ParahSamnikarshahSamhitaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.4.109", text = "परः संनिकर्षः संहिता",
    hindiExplanation = "वर्णों का अत्यन्त सामीप्य संहिता है।",
    type = SutraType.SAMJNA, chapter = 1, pada = 4, optional = false, kramaValue = 140109,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The most that may stand between two sounds, in moras; the time of a pause is no संहिता (1.4.110). */
    const val ARDHAMATRA = 0.5
    fun names(gap: Double) = gap <= ARDHAMATRA

    /** 6.1.72, 8.2.108 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.4.109 acts through 6.1.72, 8.2.108.")
}
