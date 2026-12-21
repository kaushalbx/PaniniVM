package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.58 जॄस्तम्भु… श्विभ्यश्च: अजरत्, अजारीत्; अस्तभत्, अस्तम्भीत्; अम्रुचत्, अम्रोचीत्; अश्वत्, अश्वयीत् (Kāśikā). The form with सिच् is given first.
 */
object JrstambhumrucumlucuSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.58",
    text = "जॄस्तम्भुम्रुचुम्लुचुग्रुचुग्लुचुग्लुञ्चुश्विभ्यश्च",
    hindiExplanation = "जॄ, स्तम्भ्, म्रुच्, म्लुच्, ग्रुच्, ग्लुच्, ग्लुञ्च् और श्वि के बाद च्लि को विकल्प से अङ् आदेश होता है: अजरत्, अजारीत्।",
    type = SutraType.VIBHASHA,
    chapter = 3,
    pada = 1,
    optional = true,
    kramaValue = 310058,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun site(context: DerivationState) = context.cliSite()?.takeIf { it.parasmaipada && it.id in setOf("04.0025", "09.0007", "01.0222", "01.0223", "01.0224", "01.0225", "01.0228", "01.1165") }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.replaceCli(requireNotNull(site(context)).cli, "अङ्", sutra), "3.1.58 substitutes अङ् for च्लि.")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "3.1.58 declined: च्लि takes its other substitute.", applied = false))
}
