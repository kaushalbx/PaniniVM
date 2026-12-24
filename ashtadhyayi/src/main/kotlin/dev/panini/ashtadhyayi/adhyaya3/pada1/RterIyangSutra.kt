package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.hasCurrentAffix
import dev.panini.derivation.term
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.insertAfterTerm
import dev.panini.core.SanadiAffix
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * Sūtra 3.1.29 ऋतेरीयङ्: īyaṅ after the consonant-final sautradhātu ṛt.
 * The i in the citation ṛti is not an operative root-final vowel.
 */
object RterIyangSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.29", text = "ऋतेरीयङ्",
    hindiExplanation = "ऋत् सौत्र धातु से स्वार्थ में ईयङ् प्रत्यय होता है।",
    type = SutraType.NITYA, chapter = 3, pada = 1, optional = true, kramaValue = 310029,
    role = SutraRole.Apavada, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override val appliesByDefault = false

    /** 3.1.31 आयादय आर्धधातुके वा: before an ārdhadhātuka the affix is optional; the form without it is given first. */
    override fun applyAll(state: DerivationState): List<DerivationChange> = if (beforeNic(state))
        listOf(apply(state), DerivationChange(state.withoutAyadi("01.1166"), "3.1.31: the affix is left out before णिच्."))
    else listOfNotNull(apply(state),
        DerivationChange(state, "3.1.31: the affix is optional before an ārdhadhātuka.", applied = false).takeIf { state.ayadiOptional() })

    private fun root(context: DerivationState): DerivationTerm? =
        context.allEffectiveTerms.firstOrNull { it.kind == TermKind.DHATU &&
            (it.upadesha == "ऋत्" || it.varnas == listOf(Svara.R, Vyanjana.TA)) &&
            // The तुक् that ऋ takes before ल्यप् (6.1.71) does not make it this root: प्रार्त्य.
            it.sourceDhatuId in setOf(null, "01.1166") }

    override fun matches(context: DerivationState): Boolean =
        sutra !in context.appliedSutras && context.allEffectiveTerms.none { it.hasCurrentAffix(SanadiAffix.IYANG) } &&
            // Beside a tiṅ it comes in before the doubling or the आम् of लिट्, as आय and णिङ् do.
            if (context.effectiveContext.rupa.lakara == null || root(context)?.sourceDhatuId == null) root(context) != null else context.rootForAyadi("01.1166", atLakara = context.ayadiOptional() && context.effectiveContext.rupa.lakara != dev.panini.core.Lakara.LUNG) != null

    private fun beforeNic(state: DerivationState) = state.effectiveContext.rupa.lakara != null && state.effectiveContext.requestedSanadi == setOf("णिच्")

    override fun apply(context: DerivationState): DerivationChange {
        // णिच् goes on the finished stem, as ऋतीय has lost its अ before it (6.4.48): ऋतीययति.
        if (beforeNic(context)) {
            val root = requireNotNull(root(context))
            val stem = listOf(Svara.R, Vyanjana.TA, Svara.II, Vyanjana.YA)
            return DerivationChange(context.replaceTermVarnaRange(root.id, 0, root.varnas.size, stem, emptyMap(), sutra).withoutAyadi("01.1166"),
                "3.1.29 gives the root ईयङ्; without its अ before णिच् (6.4.48) the stem is ऋतीय्.")
        }
        val iyang = SanadiAffix.IYANG.term("iyang").copy(
            createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)
        return DerivationChange(
            state = context.insertAfterTerm(requireNotNull(root(context)).id, iyang),
            explanation = "3.1.29 prescribes raw ईयङ् after the sautradhātu ऋत्.",
        )
    }
}
