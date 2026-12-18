package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 8.3.55 अपदान्तस्य मूर्धन्यः: from here to the end of the pāda, the substitute is a retroflex, and only for a sound that does not end a pada. Each ṣatva rule checks this itself.
 */
object ApadantasyaMurdhanyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.55",
    text = "अपदान्तस्य मूर्धन्यः",
    hindiExplanation = "यह अधिकार सूत्र है। यहाँ से पाद के अन्त तक, पद के अन्त में न आने वाले वर्ण के स्थान पर मूर्धन्य आदेश होता है।",
    type = SutraType.ADHIKARA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830055,
    role = SutraRole.Anuvrtti,
    action = SutraAction.ADHIKARA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "8.3.55 heading.")
}
