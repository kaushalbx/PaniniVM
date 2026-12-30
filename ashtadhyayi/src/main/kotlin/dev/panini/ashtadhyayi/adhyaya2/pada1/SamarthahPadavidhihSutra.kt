package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.1.1 समर्थः पदविधिः: राजपुरुषः from राज्ञः पुरुषः; not from भार्या राज्ञः पुरुषो देवदत्तस्य, where राज्ञः goes with भार्या. */
object SamarthahPadavidhihSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.1.1", text = "समर्थः पदविधिः",
    hindiExplanation = "पद-सम्बन्धी विधि समर्थ (परस्पर सम्बद्ध अर्थ वाले) पदों की होती है।",
    type = SutraType.PARIBHASHA, chapter = 2, pada = 1, optional = false, kramaValue = 210001,
    role = SutraRole.Paribhasha(targetScope = ParibhashaScope.GENERAL), action = SutraAction.PARIBHASHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The words are joined in sense: the speaker asks for the compound of members that belong together. */
    fun governs(sutra: Sutra<*, *>) = sutra.kramaValue in 210003..220038

    /** each sūtra of compounds, which is asked only of the members that the speaker joins asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "2.1.1 acts through each sūtra of compounds, which is asked only of the members that the speaker joins.")
}
