package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 4.2.66 छन्दोब्राह्मणानि च तद्विषयाणि: the name of a Vedic text or a brāhmaṇa by its teacher is used only of those who study or know it: कठाः, ताण्डिनः; not of the text, as पाणिनीयम् is. */
object ChandobrahmananiCaTadvishayaniSutra : Sutra<DerivationState, DerivationChange>(
    number = "4.2.66", text = "छन्दोब्राह्मणानि च तद्विषयाणि",
    hindiExplanation = "प्रोक्त प्रत्यय वाले छन्द और ब्राह्मण के नाम केवल अध्येता और वेदिता अर्थ में होते हैं।",
    type = SutraType.NITYA, chapter = 4, pada = 2, optional = false, kramaValue = 420066,
    role = SutraRole.Niyama, action = SutraAction.NIYAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** Whether the word may stand for what was taught, and not only for those who study it. */
    fun mayNameTheText(context: DerivationState) = !context.says(DerivationalEnvironment.CHANDAS)

    /** 4.3.101, 4.2.59 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "4.2.66 acts through 4.3.101, 4.2.59.")
}
