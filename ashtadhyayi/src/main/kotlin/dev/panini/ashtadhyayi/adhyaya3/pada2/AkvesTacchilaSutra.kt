package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.2.134 आ क्वेस्तच्छीलतद्धर्मतत्साधुकारिषु: the affixes from here to the क्विप् of 3.2.177 (and it too) are for one whose habit, duty or skill the act is. The speaker
 * states that sense as TACCHILYA, and the sūtras of the section ask for it.
 */
object AkvesTacchilaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.2.134", text = "आ क्वेस्तच्छीलतद्धर्मतत्साधुकारिषु",
    hindiExplanation = "३.२.१७७ के क्विप् तक के प्रत्यय स्वभाव, धर्म और कुशलता वाले कर्ता में होते हैं।",
    type = SutraType.ADHIKARA, chapter = 3, pada = 2, optional = false, kramaValue = 320134,
    role = SutraRole.Adhikara(320178), action = SutraAction.ADHIKARA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    fun governs(sutra: Sutra<*, *>) = sutra.kramaValue in 320135..320178

    override fun matches(context: DerivationState) = context.context.requestedMeaning == DerivationalMeaning.TACCHILYA && number !in context.activeAdhikaras

    override fun apply(context: DerivationState) = DerivationChange(context.activateAdhikara(number), "3.2.134: the affix is for the habit, duty or skill of the doer.")
}
