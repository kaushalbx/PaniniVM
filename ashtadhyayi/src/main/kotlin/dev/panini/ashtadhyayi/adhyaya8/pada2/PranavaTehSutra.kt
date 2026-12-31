package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.2.89 प्रणवष्टेः: in a sacrificial act, the ṭi at the end of a ṛc's pāda is replaced by the praṇava ओम्, pluta:
 * अपां रेतांसि जिन्वतो३म् (for जिन्वति). The caller says with PRANAVA that the pāda is so recited.
 */
object PranavaTehSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.89", text = "प्रणवष्टेः",
    hindiExplanation = "यज्ञकर्म में पाद के अन्त की टि के स्थान पर प्लुत प्रणव (ओ३म्) होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820089,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra, PlutaSutra {
    private fun target(state: DerivationState) = if (!state.env(DerivationalEnvironment.PRANAVA)) null
        else state.terms.lastOrNull { it.surface.isNotEmpty() }?.takeIf { t ->
            t.varnas.any { it is Svara } && state.substitutions.none { it.targetId == t.id && it.sutra == sutra }
        }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val term = requireNotNull(target(context))
        val ti = term.varnas.indexOfLast { it is Svara }
        val replaced = context.replaceTermVarnaRange(term.id, ti, term.varnas.size - ti, listOf(Svara.O, Vyanjana.MA), emptyMap(), sutra)
        return DerivationChange(replaced.withSamjnas(setOf(SamjnaAssignment(term.id, Samjna.Phono.PLUTA))),
            "$sutra: the ṭi of ${term.surface} becomes the pluta praṇava ओ३म्.")
    }
}
