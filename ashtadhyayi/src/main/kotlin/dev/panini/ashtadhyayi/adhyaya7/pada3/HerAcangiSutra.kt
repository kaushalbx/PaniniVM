package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.56 हेरचङि: the ह् of हि after the abhyāsa becomes घ्, but not before चङ्: प्रजिघाय, प्रजिघीषति, प्रजेघीयते; प्राजीहयत् (Kāśikā).
 */
object HerAcangiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.56",
    text = "हेरचङि",
    hindiExplanation = "अभ्यास से परे हि धातु के हकार को कवर्ग होता है, चङ् में नहीं: प्रजिघाय, प्रजिघीषति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730056,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || context.terms.none { it.id == "abhyasa" }) return null
        return context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }
            ?.takeIf { it.sourceDhatuId == "05.0012" && it.varnas.firstOrNull() == Vyanjana.HA && context.allEffectiveTerms.none { term -> term.upadesha == "चङ्" } }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.replaceTermVarna(requireNotNull(root(context)).id, 0, listOf(Vyanjana.GHA), sutra), "7.3.56 gives the root its guttural after the abhyāsa.")
}
