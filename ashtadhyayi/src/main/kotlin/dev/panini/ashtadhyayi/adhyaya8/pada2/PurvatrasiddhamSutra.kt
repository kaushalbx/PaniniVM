package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 8.2.1 पूर्वत्रासिद्धम्: from here to the end of the Aṣṭādhyāyī (the tripādī), each sūtra is as if not done for the sūtras before it. The engine keeps this by running the tripādī after the rest and in sūtra order.
 */
object PurvatrasiddhamSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.1",
    text = "पूर्वत्रासिद्धम्",
    hindiExplanation = "यह अधिकार सूत्र है। यहाँ से अष्टाध्यायी के अन्त तक के सूत्र (त्रिपादी) पहले के सूत्रों की दृष्टि में असिद्ध हैं, और इनमें भी बाद वाला सूत्र पहले वाले की दृष्टि में असिद्ध है।",
    type = SutraType.ADHIKARA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820001,
    role = SutraRole.Anuvrtti,
    action = SutraAction.ADHIKARA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "8.2.1 heading.")
}
