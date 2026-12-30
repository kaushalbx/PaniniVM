package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.75 एङ् प्राचां देशे: a place of the east whose first vowel is ए or ओ is one: एणीपचन, एणीपचनीयः; गोनर्दीयः. */
object EngPracamDesheSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.75", text = "एङ् प्राचां देशे",
    hindiExplanation = "पूर्व के देशवाची शब्द, जिनका पहला अच् एङ् हो, वृद्ध होते हैं।",
    type = SutraType.SAMJNA, chapter = 1, pada = 1, optional = false, kramaValue = 110075,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun names(sounds: List<Varna>, easternPlace: Boolean) = easternPlace && sounds.firstOrNull { it is Svara } in setOf(Svara.E, Svara.O)

    /** 4.2.114, 4.2.123 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.1.75 acts through 4.2.114, 4.2.123.")
}
