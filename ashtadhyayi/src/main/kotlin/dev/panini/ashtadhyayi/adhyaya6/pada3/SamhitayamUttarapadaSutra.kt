package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.3.114 संहितायाम्: a heading. What follows, up to the end of the pāda, holds in close contact: विद्मा हि त्वा, but विद्म by itself. The sūtras under it
 * ([SamhitaDirghaSutra]) ask for a following word, so the heading changes no state.
 */
object SamhitayamUttarapadaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.3.114",
    text = "संहितायाम्",
    hindiExplanation = "यहाँ से आगे के कार्य संहिता में होते हैं: विद्मा हि त्वा, पर पदपाठ में विद्म।",
    type = SutraType.ADHIKARA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630114,
    role = SutraRole.Anuvrtti,
    action = SutraAction.ADHIKARA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "6.3.114 heading.")
}
