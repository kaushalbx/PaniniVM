package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.54 आत्मनेपदेष्वन्यतरस्याम्: अलिपत, अलिप्त; असिचत, असिक्त; अह्वत, अह्वास्त (Kāśikā).
 */
object AtmanepadeshvanyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.54",
    text = "आत्मनेपदेष्वन्यतरस्याम्",
    hindiExplanation = "लिप्, सिच् और ह्वे के बाद आत्मनेपद में च्लि को विकल्प से अङ् आदेश होता है: अलिपत, अलिप्त।",
    type = SutraType.VIBHASHA,
    chapter = 3,
    pada = 1,
    optional = true,
    kramaValue = 310054,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private fun site(context: DerivationState) = context.cliSite()?.takeIf { !it.parasmaipada && it.id in LipisicihvashCaSutra.lipadi }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.replaceCli(requireNotNull(site(context)).cli, "अङ्", sutra), "3.1.54 substitutes अङ् for च्लि.")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "3.1.54 declined: च्लि takes its other substitute.", applied = false))
}
