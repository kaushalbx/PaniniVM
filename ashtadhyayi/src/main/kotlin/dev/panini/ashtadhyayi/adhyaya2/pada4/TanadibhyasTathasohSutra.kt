package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 2.4.79 तनादिभ्यस्तथासोः: अतत, अतथाः beside अतनिष्ट, अतनिष्ठाः (Kāśikā). The form with सिच् is given first.
 */
object TanadibhyasTathasohSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.79",
    text = "तनादिभ्यस्तथासोः",
    hindiExplanation = "तनादि धातुओं के बाद त और थास् परे रहते सिच् का विकल्प से लुक् होता है: अतत, अतनिष्ट।",
    type = SutraType.VIBHASHA,
    chapter = 2,
    pada = 4,
    optional = true,
    kramaValue = 240079,
    role = SutraRole.Apavada,
    action = SutraAction.LOPA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun affix(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.upadesha == "सिँच्" && it.varnas.isNotEmpty() }
        if (index <= 0 || context.effectiveContext.requestedSanadi.isNotEmpty()) return null
        if (context.terms.last().sourceTingAffix !in setOf(TingAffix.TA, TingAffix.THAS_A)) return null
        return context.terms[index].takeIf { context.terms.any { it.kind == TermKind.DHATU && it.gana == DhatuGana.TANADI } }
    }

    override fun matches(context: DerivationState) = affix(context) != null

    override fun apply(context: DerivationState) =
        // The इट् that 7.2.35 gave the सिच् goes with it.
        DerivationChange((context.terms.firstOrNull { it.id == "it-agama" }?.let { context.removeTerm(it.id, sutra) } ?: context)
            .removeTerm(requireNotNull(affix(context)).id, sutra), "2.4.79 drops सिच् by luk.")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "2.4.79 declined: सिच् stays.", applied = false))
}
