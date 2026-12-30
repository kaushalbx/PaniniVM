package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.4.77 लस्य: तिप्, तस्, झि … stand for the ल् of लट्, लिट्, लुट्, लृट्, लेट्, लोट्, लङ्, लिङ्, लुङ् and लृङ्, whatever its other letters. */
object LasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.4.77", text = "लस्य",
    hindiExplanation = "अध्याय के अन्त तक के आदेश लकार के स्थान पर होते हैं।",
    type = SutraType.ADHIKARA, chapter = 3, pada = 4, optional = false, kramaValue = 340077,
    role = SutraRole.Anuvrtti, action = SutraAction.ADHIKARA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The sūtras that it is read with. */
    fun governs(sutra: Sutra<*, *>) = sutra.kramaValue in 340078..340112

    /** each sūtra of its section asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "3.4.77 acts through each sūtra of its section.")
}
