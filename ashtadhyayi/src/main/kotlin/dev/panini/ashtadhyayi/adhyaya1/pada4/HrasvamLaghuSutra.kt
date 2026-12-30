package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.10 ह्रस्वं लघु: a short vowel is light: भेत्ता (7.3.86). */
object HrasvamLaghuSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.4.10", text = "ह्रस्वं लघु",
    hindiExplanation = "ह्रस्व स्वर लघु होता है।",
    type = SutraType.SAMJNA, chapter = 1, pada = 4, optional = false, kramaValue = 140010,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The vowel at [at] of [sounds], unless 1.4.11 makes it heavy. */
    fun names(sounds: List<Varna>, at: Int) = (sounds[at] as? Svara)?.isHrasva == true && !SamyogeGuruSutra.names(sounds, at)

    /** 7.3.86, 5.1.131 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.4.10 acts through 7.3.86, 5.1.131.")
}
