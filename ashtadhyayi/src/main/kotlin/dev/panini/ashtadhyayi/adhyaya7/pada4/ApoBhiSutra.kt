package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.48 अपो भि: अप् takes त् for its last sound before an affix that begins with भ्: अद्भिः, अद्भ्यः; but अप्सु (Kāśikā).
 */
object ApoBhiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.48",
    text = "अपो भि",
    hindiExplanation = "भकारादि प्रत्यय परे होने पर अप् के अन्त्य को तकार होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740048,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun stem(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (stem, affix) ->
        stem.upadesha == "अप्" && stem.varnas.lastOrNull() == Vyanjana.PA && affix.sourceSupAffix != null && affix.varnas.firstOrNull() == Vyanjana.BHA
    }?.first

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Vyanjana.TA), sutra), "7.4.48 puts त् for the प् of अप्.")
    }}
