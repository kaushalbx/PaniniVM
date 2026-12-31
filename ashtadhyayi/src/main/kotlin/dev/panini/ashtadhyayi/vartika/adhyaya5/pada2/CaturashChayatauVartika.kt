package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.toVarnas

/** Vārttika on 5.2.51: तुरीय, तुर्य, beside चतुर्थ. */
object CaturashChayatauVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:5.2.51:caturash-chayatau", text = "चतुरश्छयतावाद्यक्षरलोपश्च",
    hindiExplanation = "चतुर् से पूरण अर्थ में छ और यत् होते हैं और आदि अक्षर का लोप होता है: तुरीय, तुर्य।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 2, kramaValue = 520051, optional = true,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, stage = SutraStage.PRATYAYA_SELECTION,
    blocks = setOf("5.2.48", "5.2.49", "5.2.51"),
), DerivationSutra {
    override val source = SutraSource.Vartika("5.2.51", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/5/5.2.51.htm")
    override val appliesByDefault = false

    override fun matches(context: DerivationState) = context.samjnas.any { it.samjna == Samjna.PURANA } && context.terms.singleOrNull()?.varnas == CATUR

    private val CATUR = "चतुर्".toVarnas()

    private fun given(state: DerivationState, affix: String): DerivationChange {
        val stem = state.terms.single()
        val term = DerivationTerm("purana_affix", affix, TermKind.PRATYAYA, upadesha = affix, createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)
        return DerivationChange(state.deleteTermVarnas(stem.id, 0, 2, sutra).addTerm(term).withSamjnas(setOf(SamjnaAssignment(term.id, Samjna.TADDHITA))),
            "$text: $affix after चतुर्, whose first syllable goes.")
    }

    override fun apply(context: DerivationState) = given(context, "छ")

    override fun applyAll(state: DerivationState) = listOf(given(state, "छ"), given(state, "यत्"), DerivationChange(state, "$number declined: चतुर्थ.", applied = false))
}
