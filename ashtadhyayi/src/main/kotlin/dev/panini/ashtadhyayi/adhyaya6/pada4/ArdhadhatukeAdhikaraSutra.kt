package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.46 आर्धधातुके: चिकीर्षिता: up to 6.4.68 the affix that follows is ārdhadhātuka. */
object ArdhadhatukeAdhikaraSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.46", text = "आर्धधातुके",
    hindiExplanation = "६.४.६९ से पहले तक के कार्य आर्धधातुक परे होते हैं।",
    type = SutraType.ADHIKARA, chapter = 6, pada = 4, optional = false, kramaValue = 640046,
    role = SutraRole.Anuvrtti, action = SutraAction.ADHIKARA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The sūtras that it is read with. */
    fun governs(sutra: Sutra<*, *>) = sutra.kramaValue in 640047..640068

    /** each sūtra of its section asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.4.46 acts through each sūtra of its section.")
}
