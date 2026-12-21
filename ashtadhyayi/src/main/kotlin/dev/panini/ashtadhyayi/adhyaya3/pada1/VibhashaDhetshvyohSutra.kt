package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.49 विभाषा धेट्श्व्योः: अदधत् beside अधात्, अधासीत्; अशिश्वियत् beside अश्वत्, अश्वयीत् (Kāśikā). The other forms are given first.
 */
object VibhashaDhetshvyohSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.49",
    text = "विभाषा धेट्श्व्योः",
    hindiExplanation = "धेट् और श्वि के बाद च्लि को विकल्प से चङ् आदेश होता है: अदधत्, अशिश्वियत्।",
    type = SutraType.VIBHASHA,
    chapter = 3,
    pada = 1,
    optional = true,
    kramaValue = 310049,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun site(context: DerivationState) = context.cliSite()?.takeIf { it.id == "01.1050" || it.id == "01.1165" }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.replaceCli(requireNotNull(site(context)).cli, "चङ्", sutra), "3.1.49 substitutes चङ् for च्लि.")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "3.1.49 declined: च्लि takes its other substitute.", applied = false))
}
