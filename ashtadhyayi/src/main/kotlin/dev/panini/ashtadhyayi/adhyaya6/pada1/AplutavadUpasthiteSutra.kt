package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.1.129 अप्लुतवदुपस्थिते: before the upasthita, the anārṣa इति that sets a word apart in its own form, a pluta
 * is treated as not pluta, so 6.1.125 gives no prakṛtibhāva. Kāśikā: सुश्लोक३ इति → सुश्लोकेति, सुमङ्गल३ इति →
 * सुमङ्गलेति. ई३ is left to the option of 6.1.130 (उभयत्रविभाषा).
 */
object AplutavadUpasthiteSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.129",
    text = "अप्लुतवदुपस्थिते",
    hindiExplanation = "अनार्ष इति (उपस्थित) परे होने पर प्लुत अप्लुत के समान होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610129,
    role = SutraRole.Atidesha,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI,
    priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun target(state: DerivationState) =
        plutaBoundary(state) { left, right -> right.surface == "इति" && left.varnas.lastOrNull() != Svara.II }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val left = requireNotNull(target(context))
        return DerivationChange(context.asNonPluta(left), "6.1.129: ${left.surface}३ before upasthita इति is as if not pluta.")
    }
}
