package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.SamjnaAssignment
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 1.1.15 ओत्: a nipāta ending in ओ (1.1.72 येन विधिस्तदन्तस्य) is pragṛhya. Kāśikā: अहो इति, उताहो इति. */
object OtSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.15",
    text = "ओत्",
    hindiExplanation = "ओकारान्त निपात प्रगृह्य होता है।",
    type = SutraType.SAMJNA,
    chapter = 1,
    pada = 1,
    optional = false,
    kramaValue = 110015,
    role = SutraRole.Samjna,
    action = SutraAction.SAMJNA,
    scope = SutraScope.VARNA,
), DerivationSutra {
    private fun targets(context: DerivationState) = nipatas(context).filter { it.varnas.lastOrNull() == Svara.O }
    override fun matches(context: DerivationState): Boolean = targets(context).isNotEmpty()
    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.withSamjnas(targets(context).map { SamjnaAssignment(it.id, Samjna.PRAGRHYA) }.toSet()),
        "1.1.15 designates a nipāta ending in ओ as pragṛhya.")
}
