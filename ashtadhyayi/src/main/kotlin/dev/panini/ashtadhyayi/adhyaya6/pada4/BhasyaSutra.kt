package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.129 भस्य: द्विपदः पश्य, but द्विपादौ: up to 6.4.175 the aṅga is a भ (1.4.18). */
object BhasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.129", text = "भस्य",
    hindiExplanation = "अध्याय के अन्त तक के कार्य भसंज्ञक अङ्ग के होते हैं।",
    type = SutraType.ADHIKARA, chapter = 6, pada = 4, optional = false, kramaValue = 640129,
    role = SutraRole.Anuvrtti, action = SutraAction.ADHIKARA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The sūtras that it is read with. */
    fun governs(sutra: Sutra<*, *>) = sutra.kramaValue in 640130..640175

    /** each sūtra of its section asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.4.129 acts through each sūtra of its section.")
}
