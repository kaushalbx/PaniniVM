package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.areNumeralMembers
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.SpeechBoundary
import dev.panini.derivation.firstVarnaAfterTerm
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.toVarnas
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 8.3.15: khar-avasānayor visarjanīyaḥ.
 * Word-final 'r' (repha) is replaced by visarga before a khar sound
 * or at the end of a derivation (avasāna).
 */
object KharavasanayorVisarjaniyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.15",
    text = "खरवसानयोर्विसर्जनीयः",
    hindiExplanation = "पदान्त 'र्' के स्थान पर विसर्ग होता है यदि बाद में 'खर्' वर्ण हो या अवसान (विराम) हो।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830015,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = dev.panini.sutra.SutraStage.VISARJANIYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = targetTerm(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val target = requireNotNull(targetTerm(context))

        return DerivationChange(
            state = context.replaceTermVarna(target.id, target.varnas.lastIndex, listOf(Ayogavaha.VISARGA), number)
                .copy(stage = DerivationStage.FINAL),
            explanation = "8.3.15 replaces the eligible final sound with visarga before khar or explicit avasāna."
        )
    }

    // अहरादीनां पत्यादिषूपसंख्यानं कर्तव्यम् (vārttika on 8.2.70): before पति the र् of अहर्, गिर् and धुर् may stay र्, which keeps the
    // visarga away: अहर्पतिः or अहःपतिः, गीर्पतिः, धूर्पतिः.
    private val aharadi = listOf("अहर्", "गीर्", "धूर्").map { it.toVarnas() }
    private val pati = "पति".toVarnas()

    private fun aharadiBeforePati(context: DerivationState): DerivationTerm? = targetTerm(context)?.takeIf { term ->
        term.varnas in aharadi && context.terms.getOrNull(context.terms.indexOf(term) + 1)?.varnas?.take(pati.size) == pati }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val visarga = apply(state)
        val term = aharadiBeforePati(state) ?: return listOf(visarga)
        return listOf(visarga, DerivationChange(state.retainTermVarna(term.id, term.varnas.lastIndex, Vyanjana.RA, "8.2.70").copy(stage = DerivationStage.FINAL),
            "8.2.70 (vārttika अहरादीनां पत्यादिषु) keeps the र् of ${term.surface} before पति (the other option)."))
    }

    private fun targetTerm(context: DerivationState): DerivationTerm? = context.terms.firstOrNull { term ->
        // An it letter awaiting its lopa (1.3.9) is not a sound of the pada: अनीयर्'s र्.
        if ("8.2.70" in term.establishedBySutras) return@firstOrNull false
        if (term.itDesignations.isNotEmpty() || term.deferredItDesignations.isNotEmpty()) return@firstOrNull false
        val isRutva = term.varnas.lastOrNull() == Vyanjana.RA && context.substitutions.any { substitution ->
            substitution.targetId == term.id && substitution.sutra in setOf("8.2.66", "8.3.6", "8.3.7", "8.3.10", "8.3.12", "8.3.1", "8.3.9", "8.3.11") &&
                (substitution.sourceVarnaIndex == null || substitution.sourceVarnaIndex == term.varnas.lastIndex)
        }
        val isSuffixalSha = term.varnas.lastOrNull() == Vyanjana.SSA && term.kind == TermKind.PRATYAYA &&
            term.upadeshaVarnas.lastOrNull() == Vyanjana.SA
        // 8.3.15 says repha, not only repha produced by 8.2.66. A completed
        // pada licenses lexical r too; this includes a newly completed sup/tiṅ
        // combination, not just a previously formed external input. An arbitrary
        // internal r without the established designation still does not qualify.
        val isCompletedPadaRepha = term.varnas.lastOrNull() == Vyanjana.RA &&
            (context.samjnas.any { it.targetId == term.id && it.samjna == dev.panini.shiksha.Samjna.PADA } ||
                // The र् that 8.2.24 leaves at the end of a verb, its ending gone: अक्षाः.
                "8.2.24" in context.appliedSutras && term.kind == TermKind.DHATU && context.allEffectiveTerms.any { it.sourceTingAffix != null })
        // A member of a numeral compound is a pada, its सुप् dropped (1.1.62): चतुर् + शत → चतुःशत.
        val isNumeralMemberRepha = term.varnas.lastOrNull() == Vyanjana.RA && context.terms.getOrNull(context.terms.indexOf(term) + 1)
            ?.let { context.areNumeralMembers(term, it) } == true
        val next = context.firstVarnaAfterTerm(term.id)
        val environment = if (next == null) context.effectiveContext.finalBoundary == SpeechBoundary.AVASANA
            else Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.KHAR, next)
        // 8.3.16 रोः सुपि restricts the lexical repha before सुप् (चतुर्षु), recorded as a boundary block.
        val nextTerm = context.terms.dropWhile { it.id != term.id }.drop(1).firstOrNull { it.varnas.isNotEmpty() }
        val restricted = nextTerm != null && context.isBlockedAtBoundary(number, term.id, nextTerm.id)
        (isRutva || isCompletedPadaRepha || isNumeralMemberRepha || isSuffixalSha) && environment && !restricted
    }
}
