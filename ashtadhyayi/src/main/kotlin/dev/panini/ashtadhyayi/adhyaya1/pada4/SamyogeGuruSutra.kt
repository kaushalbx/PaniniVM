package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.11 संयोगे गुरु: before a conjunct it is heavy: कुण्डा, शिक्षा (3.3.103). */
object SamyogeGuruSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.4.11", text = "संयोगे गुरु",
    hindiExplanation = "संयोग परे रहते ह्रस्व गुरु होता है।",
    type = SutraType.SAMJNA, chapter = 1, pada = 4, optional = false, kramaValue = 140011,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun names(sounds: List<Varna>, at: Int) = (sounds[at] as? Svara)?.isHrasva == true && sounds.drop(at + 1).takeWhile { it !is Svara }.size > 1

    /** 3.3.103, 3.1.36 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.4.11 acts through 3.3.103, 3.1.36.")
}
