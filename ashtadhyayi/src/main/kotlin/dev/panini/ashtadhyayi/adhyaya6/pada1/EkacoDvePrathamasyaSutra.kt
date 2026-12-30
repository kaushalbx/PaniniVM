package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.1 एकाचो द्वे प्रथमस्य: heading of 6.1.2–6.1.11: the first part of the root that has one vowel is said twice: पपाच, जजागार. */
object EkacoDvePrathamasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.1", text = "एकाचो द्वे प्रथमस्य",
    hindiExplanation = "यहाँ से सम्प्रसारण के विधान तक पहले एकाच् भाग के दो होते हैं।",
    type = SutraType.ADHIKARA, chapter = 6, pada = 1, optional = false, kramaValue = 610001,
    role = SutraRole.Anuvrtti, action = SutraAction.ADHIKARA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The sūtras that it is read with. */
    fun governs(sutra: Sutra<*, *>) = sutra.kramaValue in 610001..610011

    /** The first part of [sounds] with one vowel: a root of one vowel whole (पच्), जाग of जागृ. */
    fun first(sounds: List<Varna>): List<Varna> = sounds.indices.filter { sounds[it] is Svara }.let { vowels -> if (vowels.size > 1) sounds.take(vowels[1]) else sounds }

    /** each sūtra of its section asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.1 acts through each sūtra of its section.")
}
