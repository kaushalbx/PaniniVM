package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.16 आदितश्च: मिन्नः, क्ष्विण्णः, स्विन्नः. */
object AditashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.16", text = "आदितश्च",
    hindiExplanation = "आदित् धातु से पर निष्ठा को इट् नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 2, optional = false, kramaValue = 720016,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    // त्वर् has its own option in 7.2.28, and फल् its ready-made फुल्ल (8.2.55).
    fun forbids(dhatu: DerivationTerm) = rootUpadesha(dhatu).let { withoutFinalShit(it).endsWith("ाँ") && it !in setOf("ञित्वराँ", "ञिफलाँ") }

    /** 7.2.35 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.2.16 acts through 7.2.35.")
}
