package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.2.111 उत्तरपदादिः: from here to 6.2.136 the first vowel of the second member is udātta. */
object UttarapadadihSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.111", text = "उत्तरपदादिः",
    hindiExplanation = "यहाँ से 6.2.136 तक उत्तरपद के आदि के उदात्त का अधिकार है।",
    type = SutraType.ADHIKARA, chapter = 6, pada = 2, optional = false, kramaValue = 620111,
    role = SutraRole.Anuvrtti, action = SutraAction.ADHIKARA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The sūtras that it is read with. */
    fun governs(sutra: Sutra<*, *>) = sutra.kramaValue in 620112..620136

    /** each sūtra of its section asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.2.111 acts through each sūtra of its section.")
}
