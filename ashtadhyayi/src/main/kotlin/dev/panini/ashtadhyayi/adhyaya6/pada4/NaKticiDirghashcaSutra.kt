package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.39 न क्तिचि दीर्घश्च: यन्तिः, वन्तिः, तन्तिः. */
object NaKticiDirghashcaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.39", text = "न क्तिचि दीर्घश्च",
    hindiExplanation = "क्तिच् परे अनुनासिकलोप और दीर्घ नहीं होते।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 4, optional = false, kramaValue = 640039,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(state: DerivationState) = state.terms.lastOrNull()?.let { it.id == "krt" && it.upadesha == "क्तिच्" } == true

    /** 6.4.37 (and 6.4.15) asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.4.39 acts through 6.4.37 (and 6.4.15).")
}
