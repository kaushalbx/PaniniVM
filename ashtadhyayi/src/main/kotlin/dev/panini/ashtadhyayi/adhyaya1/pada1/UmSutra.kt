package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.SamjnaAssignment
import dev.panini.derivation.term
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 1.1.18 ऊँ: in Śākalya's view उञ् before a non-Vedic इति optionally takes the substitute ऊँ (long, nasal),
 * which is itself pragṛhya. Kāśikā: ऊँ इति, beside उ इति and विति of 1.1.17.
 */
object UmSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.18",
    text = "ऊँ",
    hindiExplanation = "शाकल्य के मत में अनार्ष इति परे होने पर उञ् को विकल्प से प्रगृह्य ऊँ आदेश होता है।",
    type = SutraType.VIBHASHA,
    chapter = 1,
    pada = 1,
    optional = true,
    kramaValue = 110018,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
), DerivationSutra {
    private fun targets(context: DerivationState) = nipatas(context).filter { isUnBeforeIti(context, it) }
    override fun matches(context: DerivationState): Boolean = targets(context).isNotEmpty()
    override fun apply(context: DerivationState): DerivationChange {
        var state = context
        for (term in targets(context)) state = state.replaceTermVarna(term.id, 0, listOf(Svara.UU), sutra, nasalizedReplacement = true)
            .withSamjnas(setOf(SamjnaAssignment(term.id, Samjna.PRAGRHYA)))
        return DerivationChange(state, "1.1.18 optionally substitutes the pragṛhya ऊँ for उञ् before इति (Śākalya).")
    }
}
