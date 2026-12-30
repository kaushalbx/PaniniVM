package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.27 ऊकालोऽज्झ्रस्वदीर्घप्लुतः: a vowel of the time of उ, ऊ, ऊ३ is short, long, protracted: दधि, कुमारी, देवदत्त३. */
object UkaloAjSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.27", text = "ऊकालोऽज्झ्रस्वदीर्घप्लुतः",
    hindiExplanation = "उ, ऊ, ऊ३ के काल वाले अच् ह्रस्व, दीर्घ, प्लुत होते हैं।",
    type = SutraType.SAMJNA, chapter = 1, pada = 2, optional = false, kramaValue = 120027,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    enum class Kala(val matras: Int) { HRASVA(1), DIRGHA(2), PLUTA(3) }

    fun names(matras: Int): Kala? = Kala.entries.firstOrNull { it.matras == matras }
    fun names(vowel: Svara, pluta: Boolean = false) = if (pluta) Kala.PLUTA else if (vowel.isHrasva) Kala.HRASVA else Kala.DIRGHA

    /** 6.1.101, 8.2.82 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.27 acts through 6.1.101, 8.2.82.")
}
