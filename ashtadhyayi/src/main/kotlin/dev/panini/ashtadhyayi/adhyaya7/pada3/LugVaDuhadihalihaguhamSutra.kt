package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.73 लुग्वा दुहदिहलिहगुहामात्मनेपदे दन्त्ये: अदुग्ध, अधुक्षत; अलीढ, अलिक्षत; अदुह्वहि, अधुक्षावहि (Kāśikā). The form with क्स is given first.
 */
object LugVaDuhadihalihaguhamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.73",
    text = "लुग्वा दुहदिहलिहगुहामात्मनेपदे दन्त्ये",
    hindiExplanation = "दुह्, दिह्, लिह् और गुह् के बाद दन्त्यादि आत्मनेपद प्रत्यय परे क्स का विकल्प से लुक् होता है: अदुग्ध, अधुक्षत।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 3,
    optional = true,
    kramaValue = 730073,
    role = SutraRole.Apavada,
    action = SutraAction.LOPA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun affix(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.upadesha == "क्स" && it.varnas.isNotEmpty() && !it.itProcessingPending }
        if (index <= 0 || context.terms[index - 1].sourceDhatuId !in setOf("02.0004", "02.0005", "02.0006", "01.1043")) return null
        val ending = context.terms.last()
        if (ending.sourceTingAffix?.pada != PadaType.ATMANEPADA) return null
        // The व् of वहि counts as dental (Kāśikā).
        return context.terms[index].takeIf { ending.varnas.firstOrNull() in setOf(Vyanjana.TA, Vyanjana.THA, Vyanjana.DHA, Vyanjana.VA) }
    }

    override fun matches(context: DerivationState) = affix(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.removeTerm(requireNotNull(affix(context)).id, sutra), "7.3.73 drops क्स by luk.")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "7.3.73 declined: क्स stays.", applied = false))
}
