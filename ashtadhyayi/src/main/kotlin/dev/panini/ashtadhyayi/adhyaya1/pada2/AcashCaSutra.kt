package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.28 अचश्च: short, long and protracted, where they are taught by name, stand for a vowel only: अतिरि, but सुवाग् ब्राह्मणकुलम्. */
object AcashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.28", text = "अचश्च",
    hindiExplanation = "ह्रस्व, दीर्घ, प्लुत अच् के ही स्थान में होते हैं।",
    type = SutraType.PARIBHASHA, chapter = 1, pada = 2, optional = false, kramaValue = 120028,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The sound at whose place a substitute named ह्रस्व, दीर्घ or प्लुत comes, or null. */
    fun place(sound: Varna): Svara? = sound as? Svara

    /** 1.2.47, 7.4.25 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.28 acts through 1.2.47, 7.4.25.")
}
