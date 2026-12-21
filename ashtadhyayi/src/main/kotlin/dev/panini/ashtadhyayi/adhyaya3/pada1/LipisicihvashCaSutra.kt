package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.53 लिपिसिचिह्वश्च: अलिपत्, असिचत्, आह्वत्. In the ātmanepada 3.1.54 makes it optional.
 */
object LipisicihvashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.53",
    text = "लिपिसिचिह्वश्च",
    hindiExplanation = "लिप्, सिच् और ह्वे के बाद च्लि को अङ् आदेश होता है; आत्मनेपद में विकल्प से (३.१.५४)।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 1,
    optional = false,
    kramaValue = 310053,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    /** लिपँ, षिचँ, ह्वेञ्. */
    internal val lipadi = setOf("06.0169", "06.0170", "01.1163")

    private fun site(context: DerivationState) = context.cliSite()?.takeIf { it.parasmaipada && it.id in lipadi }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.replaceCli(requireNotNull(site(context)).cli, "अङ्", sutra), "3.1.53 substitutes अङ् for च्लि.")
}
