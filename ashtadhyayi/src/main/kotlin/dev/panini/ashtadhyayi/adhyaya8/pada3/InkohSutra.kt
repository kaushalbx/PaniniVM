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
 * 8.3.57 इण्कोः: the ṣatva that follows comes only after an इण् or a कु sound. The rules check this with inKuNimitta.
 */
object InkohSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.57",
    text = "इण्कोः",
    hindiExplanation = "यह अधिकार सूत्र है। आगे कहा गया षत्व इण् (इ, उ, ऋ, ऌ, ए, ओ, ऐ, औ, ह, य, व, र, ल) या कवर्ग के बाद ही होता है।",
    type = SutraType.ADHIKARA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830057,
    role = SutraRole.Anuvrtti,
    action = SutraAction.ADHIKARA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "8.3.57 heading.")
}
