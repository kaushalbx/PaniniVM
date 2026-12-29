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
 * 1.1.13 शे: the substitute शे of a सुप् (7.1.39 सुपां सुलुक्…, a Vedic rule) is pragṛhya. Kāśikā: अस्मे इन्द्राबृहस्पती, युष्मे इति, त्वे इति, मे इति.
 * The caller states that the word was formed with शे; an ordinary word in ए (मे, for मम) is not one.
 */
object SheSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.13",
    text = "शे",
    hindiExplanation = "छन्द में सुप् के स्थान पर हुआ शे प्रगृह्य होता है।",
    type = SutraType.SAMJNA,
    chapter = 1,
    pada = 1,
    optional = false,
    kramaValue = 110013,
    role = SutraRole.Samjna,
    action = SutraAction.SAMJNA,
    scope = SutraScope.VARNA,
), DerivationSutra {
    private fun targets(context: DerivationState) = context.terms.filter { term ->
        "शे" in term.sourceSuffixUpadeshas && term.varnas.lastOrNull() == Svara.E &&
            context.samjnas.none { it.targetId == term.id && it.samjna == Samjna.PRAGRHYA }
    }
    override fun matches(context: DerivationState): Boolean = targets(context).isNotEmpty()
    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.withSamjnas(targets(context).map { SamjnaAssignment(it.id, Samjna.PRAGRHYA) }.toSet()),
        "1.1.13 designates the substitute शे as pragṛhya.")
}
