package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.65 ण्य आवश्यके: अवश्यपाच्यम्, अवश्यवाच्यम्, अवश्यरेच्यम्; elsewhere पाक्यम्, रेक्यम्. */
object NyaAvashyakeSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.65", text = "ण्य आवश्यके",
    hindiExplanation = "आवश्यक अर्थ वाले ण्य में कुत्व नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 3, optional = false, kramaValue = 730065,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(affix: DerivationTerm, context: DerivationState) = affix.matchesAffix(KrtAffix.NYAT) && context.says(DerivationalEnvironment.AVASHYAKA)

    /** 7.3.52 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.65 acts through 7.3.52.")
}
