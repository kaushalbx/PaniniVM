package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.68 प्रयोज्यनियोज्यौ शक्यार्थे: प्रयोज्यः, नियोज्यः; elsewhere प्रयोग्यः, नियोग्यः. */
object PrayojyaniyojyauSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.68", text = "प्रयोज्यनियोज्यौ शक्यार्थे",
    hindiExplanation = "शक्य अर्थ में प्रयोज्य, नियोज्य में कुत्व नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 3, optional = false, kramaValue = 730068,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(root: DerivationTerm, affix: DerivationTerm, context: DerivationState) = root.surface in setOf("युज्", "योज्") && affix.matchesAffix(KrtAffix.NYAT) &&
        context.says(DerivationalEnvironment.SHAKYA_ARTHA) && context.terms.any { it.upadesha in setOf("प्र", "नि") }

    /** 7.3.52 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.68 acts through 7.3.52.")
}
