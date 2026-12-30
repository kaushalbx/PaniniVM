package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 4.1.1 ङ्याप्प्रातिपदिकात्: from here to the end of the fifth book the affixes come after a word in ङी or आप् or a prātipadika. */
object NgyapPratipadikatSutra : Sutra<DerivationState, DerivationChange>(
    number = "4.1.1", text = "ङ्याप्प्रातिपदिकात्",
    hindiExplanation = "यहाँ से पाँचवें अध्याय के अन्त तक ङ्यन्त, आबन्त और प्रातिपदिक से प्रत्यय होते हैं।",
    type = SutraType.ADHIKARA, chapter = 4, pada = 1, optional = false, kramaValue = 410001,
    role = SutraRole.Anuvrtti, action = SutraAction.ADHIKARA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The sūtras that it is read with. */
    fun governs(sutra: Sutra<*, *>) = sutra.kramaValue in 410002..540160

    /** each sūtra of its section asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "4.1.1 acts through each sūtra of its section.")
}
