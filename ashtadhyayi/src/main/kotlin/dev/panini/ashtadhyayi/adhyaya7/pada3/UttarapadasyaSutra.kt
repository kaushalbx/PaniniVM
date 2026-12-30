package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.10 उत्तरपदस्य: read with each sūtra up to 7.3.31: पूर्ववार्षिकम्. */
object UttarapadasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.10", text = "उत्तरपदस्य",
    hindiExplanation = "यहाँ से 7.3.31 तक के कार्य उत्तरपद को होते हैं।",
    type = SutraType.ADHIKARA, chapter = 7, pada = 3, optional = false, kramaValue = 730010,
    role = SutraRole.Anuvrtti, action = SutraAction.ADHIKARA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The sūtras that it is read with. */
    fun governs(sutra: Sutra<*, *>) = sutra.kramaValue in 730010..730031

    /** each sūtra of its section asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.10 acts through each sūtra of its section.")
}
