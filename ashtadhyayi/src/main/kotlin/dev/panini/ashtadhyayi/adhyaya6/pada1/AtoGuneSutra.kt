package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya6.pada4.saidWithMang
import dev.panini.core.DhatuGana
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.core.SanadiAffix
import dev.panini.derivation.matchesAffix
import dev.panini.derivation.TermKind
import dev.panini.derivation.pararupaAtBoundary
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.firstVarna
import dev.panini.shiksha.lastVarna
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.1.97: ato guṇe.
 * When an 'a' (short) is followed by a guṇa vowel (a, e, o) in an affix,
 * the single substitute for both is the latter vowel (pararūpa).
 */
object AtoGuneSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.97",
    text = "अतो गुणे",
    hindiExplanation = "अपदान्त अकार के बाद गुण संज्ञक वर्ण (अ, ए, ओ) परे होने पर पररूप एकादेश होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610097,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    blocks = setOf("6.1.101"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.stage == DerivationStage.INITIAL || context.stage == DerivationStage.PRATYAYA_SELECTED) return false
        // Before चङ् the root is doubled first (6.1.11): अदधन्.
        if (context.terms.any { it.upadesha == "चङ्" } && context.terms.none { it.id == "abhyasa" }) return false
        // The अट् or आट् of लङ् comes before यक् joins the ending: ऐज्यन्त.
        if (context.terms.any { it.upadesha == "यक्" } && context.effectiveContext.rupa.lakara == dev.panini.core.Lakara.LANG && !context.saidWithMang() && context.allEffectiveTerms.none { it.id == "at-agama" }) return false
        if (pendingPair(context) != null) return true
        if (context.terms.size < 2) return false
        val pairIndex = targetPairIndex(context) ?: return false
        val stem = context.terms[pairIndex]
        val affix = context.terms[pairIndex + 1]
        if (pairIndex > 0 && stem.id == "shap") {
            val previous = context.terms[pairIndex - 1]
            if (previous.matchesAffix(SanadiAffix.NIC) && previous.varnas.lastOrNull() in setOf(Svara.E, Svara.AI, Svara.O, Svara.AU)) return false
        }
        if (stem.id == "shap" && context.terms.any { it.kind == TermKind.DHATU && it.gana == DhatuGana.ADADI }) return false

        // The following guṇa vowel belongs to an affix. A second lexical pada is
        // external sandhi and remains eligible for rules such as 6.1.101.
        if (affix.kind != TermKind.PRATYAYA && !affix.isPlacedBeginningAugment(context)) return false

        // 1. Stem must end in short 'a'
        if (stem.varnas.lastOrNull() != Svara.A) return false

        // 2. Affix must start with a Guṇa vowel
        val isGuna = affix.varnas.firstOrNull() in setOf(Svara.A, Svara.E, Svara.O)

        return isGuna
    }

    override fun apply(context: DerivationState): DerivationChange {
        pendingPair(context)?.let { term ->
            val pending = requireNotNull(term.pendingBaseComposition)
            require(term.varnas.drop(pending.index).take(2) == pending.originalPair) {
                "Pending base junction changed before composition."
            }
            val composed = context.replaceTermVarnaRange(term.id, pending.index, 2,
                listOf(pending.originalPair[1]), mapOf(0 to 1), sutra)
            return DerivationChange(composed.replaceTerm(term.id,
                composed.terms.single { it.id == term.id }.copy(pendingBaseComposition = null)),
                "6.1.97 composes the pending internal a + guna junction, retaining the following vowel.")
        }
        val terms = context.terms
        val pairIndex = requireNotNull(targetPairIndex(context))
        val stem = terms[pairIndex]
        val affix = terms[pairIndex + 1]

        val affixVarnas = affix.varnas
        val replacement = listOf(affixVarnas.first())

        val newSamjnas = context.samjnas.map {
            if (it.targetId == affix.id && it.samjna != Samjna.PRATYAYA) it.copy(targetId = stem.id) else it
        }.toSet()
        val merged = context.pararupaAtBoundary(stem.id, affix.id, sutra)
            .copy(stage = DerivationStage.ANGAKARYA, samjnas = newSamjnas)
        val survivingStem = merged.terms.single { it.id == stem.id }

        return DerivationChange(
            state = merged.replaceTerm(
                stem.id, survivingStem.copy(sthaniProps = stem.sthaniProps ?: affix.sthaniProps),
            ),
            explanation = "6.1.97: Pararūpa substitution (${replacement.toDevanagari()}) for a + ${affixVarnas.first()}."
        )
    }

    private fun targetPairIndex(context: DerivationState): Int? {
        context.terms.indices.firstOrNull { index ->
            index < context.terms.lastIndex &&
                context.terms[index + 1].isPlacedBeginningAugment(context) &&
                context.terms[index + 1].varnas.firstOrNull() in setOf(Svara.A, Svara.E, Svara.O)
        }?.let { return it }
        return context.terms.lastIndex - 1
    }
    private fun pendingPair(context: DerivationState) = context.terms.firstOrNull { term ->
        term.pendingBaseComposition?.originalPair?.let { pair ->
            pair[0] == Svara.A && pair[1] in setOf(Svara.A, Svara.E, Svara.O)
        } == true
    }
    private fun dev.panini.derivation.DerivationTerm.isPlacedBeginningAugment(context: DerivationState): Boolean =
        kind == TermKind.AGAMA &&
            !mergeIntoAugmentTarget &&
            augmentTargetId?.let { targetId -> context.terms.any { it.id == targetId && it.kind == TermKind.PRATYAYA } } == true &&
            "1.1.46" in establishedBySutras
}
