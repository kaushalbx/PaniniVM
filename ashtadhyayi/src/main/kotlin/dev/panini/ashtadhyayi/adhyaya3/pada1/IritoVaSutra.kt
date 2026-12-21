package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.57 इरितो वा: अभिदत्, अभैत्सीत्; अच्छिदत्, अच्छैत्सीत्; अदर्शत्, अद्राक्षीत् (3.1.47). The form with सिच् is given first.
 */
object IritoVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.57",
    text = "इरितो वा",
    hindiExplanation = "जिस धातु का इर् इत् है उसके बाद परस्मैपद में च्लि को विकल्प से अङ् आदेश होता है: अभिदत्, अभैत्सीत्।",
    type = SutraType.VIBHASHA,
    chapter = 3,
    pada = 1,
    optional = true,
    kramaValue = 310057,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun site(context: DerivationState) = context.cliSite()?.takeIf { it.parasmaipada && dev.panini.dhatupatha.DhatuPatha.find(it.id.orEmpty())?.upadesha?.endsWith("िँर्") == true }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.replaceCli(requireNotNull(site(context)).cli, "अङ्", sutra), "3.1.57 substitutes अङ् for च्लि.")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "3.1.57 declined: च्लि takes its other substitute.", applied = false))
}
