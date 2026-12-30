package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.2.143 अन्तः: from here to the end of the pāda the end of the second member is udātta. */
object AntahUttarapadasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.143", text = "अन्तः",
    hindiExplanation = "यहाँ से पाद के अन्त तक उत्तरपद के अन्त के उदात्त का अधिकार है।",
    type = SutraType.ADHIKARA, chapter = 6, pada = 2, optional = false, kramaValue = 620143,
    role = SutraRole.Anuvrtti, action = SutraAction.ADHIKARA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The sūtras that it is read with. */
    fun governs(sutra: Sutra<*, *>) = sutra.kramaValue in 620144..620199

    /** each sūtra of its section asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.2.143 acts through each sūtra of its section.")
}
