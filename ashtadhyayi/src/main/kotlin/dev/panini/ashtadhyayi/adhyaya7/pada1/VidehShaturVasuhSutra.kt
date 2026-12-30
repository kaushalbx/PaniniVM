package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.adhyaya6.pada4.verbalRoot
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.36 विदेः शतुर्वसुः: विद्वान्, विद्वांसौ; and, as some carry on अन्यतरस्याम्, विदन्, विदन्तौ. */
object VidehShaturVasuhSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.36", text = "विदेः शतुर्वसुः",
    hindiExplanation = "विद् (अदादि) से पर शतृ को वसु आदेश होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710036,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.terms.last().let { it.upadesha in setOf("शतृँ", "शतृ") && !it.itProcessingPending } && context.verbalRoot()?.sourceDhatuId == "02.0059" && context.terms.none { it.upadesha == "शप्" && it.varnas.isNotEmpty() }

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarnaRange(context.terms.last().id, 0, context.terms.last().varnas.size, listOf(Vyanjana.VA, Svara.A, Vyanjana.SA), emptyMap(), sutra).let { state -> state.replaceTerm(state.terms.last().id, state.terms.last().let { it.copy(establishedBySutras = it.establishedBySutras + sutra) }) }, "7.1.36 puts वसु for शतृ after विद्.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.1.36 declined.", applied = false))
}
