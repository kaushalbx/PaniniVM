package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.37 न सम्प्रसारणे सम्प्रसारणम्: of two semivowels only the last takes samprasāraṇa: विद्धः, विचितः, संवीतः. */
object NaSamprasaraneSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.37", text = "न सम्प्रसारणे सम्प्रसारणम्",
    hindiExplanation = "सम्प्रसारण परे रहते पूर्व यण् को सम्प्रसारण नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 1, optional = false, kramaValue = 610037,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** Where samprasāraṇa falls in [sounds]: the last of its semivowels that stands before a vowel. */
    fun site(sounds: List<Varna>, yan: Set<Varna> = setOf(Vyanjana.YA, Vyanjana.VA)): Int? = sounds.indices.lastOrNull { sounds[it] in yan && sounds.getOrNull(it + 1) is Svara }

    /** the samprasāraṇa rules asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.37 acts through the samprasāraṇa rules.")
}
