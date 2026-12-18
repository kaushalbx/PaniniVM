package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.1.100 नित्यमाम्रेडिते डाचि: before an āmreḍita followed by डाच्, the त् of the अत् before it takes the following
 * sound as pararūpa, always. Kāśikā: पटत् + पटत् + डाच् → पटपटा करोति. Here the doubled imitation is one term, so
 * the त् closing its first half gives way to the प that opens the āmreḍita.
 */
object NityamAmrediteDaciSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.100",
    text = "नित्यमाम्रेडिते डाचि",
    hindiExplanation = "डाच् परक आम्रेडित परे होने पर अत् के तकार को नित्य पररूप होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610100,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun target(state: DerivationState): DerivationTerm? {
        val index = state.terms.indexOfFirst { it.upadesha == "डाच्" }
        val stem = state.terms.getOrNull(index - 1) ?: return null
        if (!isAnukarana(state, stem) || !isAmreditaAnukarana(stem)) return null
        val half = stem.varnas.size / 2
        return stem.takeIf { stem.varnas.subList(half - 2, half) == listOf(Svara.A, Vyanjana.TA) }
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(target(context))
        val half = stem.varnas.size / 2
        return DerivationChange(context.deleteTermVarnas(stem.id, half - 1, 1, sutra),
            "6.1.100: pararūpa of the त् before the āmreḍita and डाच्.")
    }
}
