package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * Vārttika on 5.4.57 डाचि बहुलं द्वे भवतः: before डाच् the imitation is said twice (पटत् पटत्), the second being
 * its āmreḍita (8.1.2), so 6.1.100 can act. Kāśikā: पटपटा करोति.
 */
object DaciDveSutra : Sutra<DerivationState, DerivationChange>(
    number = "vartika:5.4.57:daci-dve",
    text = "डाचि बहुलं द्वे भवतः",
    hindiExplanation = "डाच् परे होने पर अनुकरण का द्वित्व होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540057,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = sutra !in context.appliedSutras &&
        anukarana(context) != null && context.terms.any { it.upadesha == "डाच्" }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(anukarana(context))
        val doubled = stem.varnas + stem.varnas
        val text = doubled.toDevanagari()
        return DerivationChange(context.replaceTerm(stem.id, DerivationTerm(stem.id, text, stem.kind, upadesha = text, createdBySutra = sutra)),
            "डाचि द्वे: ${stem.surface} is said twice before डाच्.")
    }
}
