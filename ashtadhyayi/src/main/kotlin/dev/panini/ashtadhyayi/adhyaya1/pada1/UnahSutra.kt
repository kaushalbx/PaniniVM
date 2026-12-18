package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.SamjnaAssignment
import dev.panini.shiksha.Samjna
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 1.1.17 उञः: in Śākalya's view (शाकल्यस्य इतावनार्षे from 1.1.16) उञ् is pragṛhya before a non-Vedic इति, so
 * beside it ordinary sandhi stands. Kāśikā: उ इति, विति. The third form, ऊँ इति, is 1.1.18 (UmSutra).
 */
object UnahSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.17",
    text = "उञः",
    hindiExplanation = "शाकल्य के मत में अनार्ष इति परे होने पर उञ् प्रगृह्य होता है।",
    type = SutraType.VIBHASHA,
    chapter = 1,
    pada = 1,
    optional = true,
    kramaValue = 110017,
    role = SutraRole.Samjna,
    action = SutraAction.SAMJNA,
    scope = SutraScope.VARNA,
), DerivationSutra {
    private fun targets(context: DerivationState) = nipatas(context).filter { isUnBeforeIti(context, it) }
    override fun matches(context: DerivationState): Boolean = targets(context).isNotEmpty()
    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.withSamjnas(targets(context).map { SamjnaAssignment(it.id, Samjna.PRAGRHYA) }.toSet()),
        "1.1.17 optionally designates उञ् before इति as pragṛhya (Śākalya).")
}
