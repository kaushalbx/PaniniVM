package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.22 असिद्धवदत्राभात्: एधि, शाधि: for each other the rules up to 6.4.129 are as if not done; the engine shows such a rule the state without the work of the others (SutraVisibility.ASIDDHAVAT). */
object AsiddhavadatrabhatSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.22", text = "असिद्धवदत्राभात्",
    hindiExplanation = "यहाँ से भ-अधिकार तक का कार्य उसी निमित्त वाले दूसरे कार्य के लिए असिद्ध जैसा होता है।",
    type = SutraType.ADHIKARA, chapter = 6, pada = 4, optional = false, kramaValue = 640022,
    role = SutraRole.Anuvrtti, action = SutraAction.ADHIKARA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The sūtras that it is read with. */
    fun governs(sutra: Sutra<*, *>) = sutra.kramaValue in 640022..640129

    /** each sūtra of its section asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.4.22 acts through each sūtra of its section.")
}
