package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.2.107 एचोऽप्रगृह्यस्यादूराद्धूते पूर्वस्यार्धस्यादुत्तरस्येदुतौ: of a pluta एच् that is not pragṛhya, and not in
 * calling from afar, the first half becomes (pluta) आ and the second half इ (for ए, ऐ) or उ (for ओ, औ).
 * Kāśikā: अग्निभूते → अग्निभूता३इ, पटो → पटा३उ. Only in the five situations of [ecSplitAllowed]; not in calling from afar.
 */
object EcoApragrhyasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.107", text = "एचोऽप्रगृह्यस्यादूराद्धूते पूर्वस्यार्धस्यादुत्तरस्येदुतौ",
    hindiExplanation = "दूर से बुलाने के अतिरिक्त अप्रगृह्य प्लुत एच् के पूर्वार्ध को आ और उत्तरार्ध को इ/उ होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820107,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private val halves = mapOf(Svara.E to Svara.I, Svara.AI to Svara.I, Svara.O to Svara.U, Svara.AU to Svara.U)
    private fun target(state: DerivationState) = if (!ecSplitAllowed(state)) null else state.terms.firstOrNull { term ->
        term.varnas.lastOrNull() in halves && state.has(term, Samjna.Phono.PLUTA) && !state.has(term, Samjna.PRAGRHYA) &&
            state.substitutions.none { it.targetId == term.id && it.sutra == sutra }
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val term = requireNotNull(target(context))
        val second = halves.getValue(term.varnas.last() as Svara)
        return DerivationChange(context.replaceTermVarna(term.id, term.varnas.lastIndex, listOf(Svara.AA, second), sutra),
            "8.2.107 splits the pluta ${term.varnas.last().devanagari} of ${term.surface} into आ३ and ${second.devanagari}.")
    }
}
