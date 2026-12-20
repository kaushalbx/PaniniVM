package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.69 दीर्घ इणः किति: before a kit लिट् ending the abhyāsa of इण् is long: ईयतुः, ईयुः; but इयाय, इययिथ (Kāśikā).
 */
object DirghaInahKitiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.69",
    text = "दीर्घ इणः किति",
    hindiExplanation = "कित् लिट् परे रहते इण् के अभ्यास को दीर्घ होता है: ईयतुः, ईयुः।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740069,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun abhyasa(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || context.effectiveContext.rupa.lakara != Lakara.LIT) return null
        if (context.terms.none { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId == "02.0040" }) return null
        if ("1.2.5" !in context.terms.last().establishedBySutras) return null
        return context.terms.firstOrNull { it.id == "abhyasa" && it.varnas == listOf(Svara.I) }
    }

    override fun matches(context: DerivationState) = abhyasa(context) != null

    override fun apply(context: DerivationState): DerivationChange =
        DerivationChange(context.replaceTermVarna("abhyasa", 0, listOf(Svara.II), sutra), "7.4.69 lengthens the abhyāsa of इण्.")
}
