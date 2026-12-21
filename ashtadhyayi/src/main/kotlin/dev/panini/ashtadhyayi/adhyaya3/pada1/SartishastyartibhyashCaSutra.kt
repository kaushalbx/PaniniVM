package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.56 सर्तिशास्त्यर्तिभ्यश्च: असरत्, अशिषत्, आरत्. The Kāśikā names सृ गतौ, शासु अनुशिष्टौ and ऋ गतौ, and limits none of them to a gaṇa.
 */
object SartishastyartibhyashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.56",
    text = "सर्तिशास्त्यर्तिभ्यश्च",
    hindiExplanation = "सृ, शास् और ऋ के बाद च्लि को अङ् आदेश होता है: असरत्, अशिषत्, आरत्।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 1,
    optional = false,
    kramaValue = 310056,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private fun site(context: DerivationState) = context.cliSite()?.takeIf { it.id in setOf("01.1085", "03.0018", "02.0070", "01.1086", "03.0017") }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.replaceCli(requireNotNull(site(context)).cli, "अङ्", sutra), "3.1.56 substitutes अङ् for च्लि.")
}
