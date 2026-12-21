package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.61 दीपजनबुधपूरितायिप्यायिभ्योऽन्यतरस्याम्: अदीपि, अदीपिष्ट; अजनि, अजनिष्ट; अबोधि, अबुद्ध (Kāśikā). The form with सिच् is given first.
 */
object DipajanabudhaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.61",
    text = "दीपजनबुधपूरितायिप्यायिभ्योऽन्यतरस्याम्",
    hindiExplanation = "दीप्, जन्, बुध्, पूर्, ताय् और प्याय् के बाद त परे रहते च्लि को विकल्प से चिण् आदेश होता है: अदीपि, अदीपिष्ट।",
    type = SutraType.VIBHASHA,
    chapter = 3,
    pada = 1,
    optional = true,
    kramaValue = 310061,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun site(context: DerivationState) = context.cliSite()?.takeIf { it.id in setOf("04.0045", "04.0044", "04.0068", "04.0046", "01.0562", "01.0561") && it.ending.hasCurrentAffix(TingAffix.TA) }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.replaceCli(requireNotNull(site(context)).cli, "चिण्", sutra), "3.1.61 substitutes चिण् for च्लि.")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "3.1.61 declined: च्लि takes its other substitute.", applied = false))
}
