package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.60 चिण् ते पदः: अपादि, but अपत्साताम् (Kāśikā).
 */
object CinTePadahSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.60",
    text = "चिण् ते पदः",
    hindiExplanation = "पद् के बाद त परे रहते च्लि को चिण् आदेश होता है: उदपादि।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 1,
    optional = false,
    kramaValue = 310060,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private fun site(context: DerivationState) = context.cliSite()?.takeIf { it.id == "04.0065" && it.ending.hasCurrentAffix(TingAffix.TA) }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.replaceCli(requireNotNull(site(context)).cli, "चिण्", sutra), "3.1.60 substitutes चिण् for च्लि.")
}
