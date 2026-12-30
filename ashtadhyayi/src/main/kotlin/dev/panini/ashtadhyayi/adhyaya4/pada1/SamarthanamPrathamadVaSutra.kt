package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 4.1.82 समर्थानां प्रथमाद्वा: from here to 5.2.140 the affix comes after the first named of the words that go together, and as an option, so that उपगोरपत्यम् may be said too. */
object SamarthanamPrathamadVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "4.1.82", text = "समर्थानां प्रथमाद्वा",
    hindiExplanation = "यहाँ से 5.2.140 तक समर्थों में प्रथम से विकल्प से प्रत्यय होता है।",
    type = SutraType.ADHIKARA, chapter = 4, pada = 1, optional = false, kramaValue = 410082,
    role = SutraRole.Anuvrtti, action = SutraAction.ADHIKARA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The sūtras that it is read with. */
    fun governs(sutra: Sutra<*, *>) = sutra.kramaValue in 410083..520140

    /** each sūtra of its section asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "4.1.82 acts through each sūtra of its section.")
}
