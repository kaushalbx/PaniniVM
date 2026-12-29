package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.core.DhatuGana
import dev.panini.core.SanadiAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermCompositionDomain
import dev.panini.derivation.TermKind
import dev.panini.derivation.findInternalVowelJunction
import dev.panini.derivation.matchesAffix
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varnamala
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 6.1.88: a/ā + ec -> vṛddhi. An apavāda to 6.1.87 (Ad Guna). */
object VrddhirEciSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.88",
    text = "वृद्धिरेचि",
    hindiExplanation = "अ या आ के बाद एच् (ए, ऐ, ओ, औ) आए तो पूर्व और पर के स्थान पर एक वृद्ध्यादेश होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610088,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
    priority = SutraPriority.APAVADA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.stage == DerivationStage.INITIAL || context.stage == DerivationStage.PRATYAYA_SELECTED) return false
        if (internalPair(context) != null) return true
        if (context.terms.size < 2) return false
        if (augmentRootPair(context) != null || numeralPair(context) != null || vrddhiPair(context) != null) return true
        val leftTerm = context.terms[context.terms.size - 2]
        if (leftTerm.id == "shap" && context.terms.size > 2) {
            val previous = context.terms[context.terms.size - 3]
            if (previous.matchesAffix(SanadiAffix.NIC) && previous.varnas.lastOrNull()?.let {
                    Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.EC, it)
                } == true
            ) return false
        }
        if (leftTerm.id == "shap" && context.terms.any { it.kind == TermKind.DHATU && it.gana == DhatuGana.ADADI }) return false
        // 6.1.125 प्लुतप्रगृह्या अचि नित्यम्: a pragṛhya or pluta before the ec keeps its form.
        if (context.isBlockedAtBoundary(sutra, leftTerm.id, context.terms.last().id)) return false
        val right = context.terms.last().varnas.firstOrNull() ?: return false

        val engine = Ashtadhyayi.pratyaharaEngine
        val isA = leftTerm.varnas.lastOrNull() in setOf(Svara.A, Svara.AA)
        return isA && engine.contains(Pratyahara.EC, right)
    }

    override fun apply(context: DerivationState): DerivationChange {
        internalPair(context)?.let { (term, index) ->
            val replacement = requireNotNull(Varnamala.getVrddhi(term.varnas[index + 1] as Svara))
            return DerivationChange(context.replaceTermVarnaRange(term.id, index, 2, replacement,
                mapOf(0 to 1), sutra).copy(stage = DerivationStage.PADA_FORMED),
                "6.1.88 coalesces internal a/ā and ec by vṛddhi, retaining the containing term.")
        }
        val terms = context.terms
        augmentRootPair(context)?.let { index ->
            val augment = terms[index]
            val root = terms[index + 1]
            val rootVarnas = root.varnas
            val rootVowel = rootVarnas.first() as Svara
            val substitute = requireNotNull(Varnamala.getVrddhi(rootVowel)) {
                "Unsupported ec vowel in ${root.surface}"
            }
            return DerivationChange(
                state = context.coalescePrecedingAugmentVowel(root.id, augment.id, substitute, sutra)
                    .copy(stage = DerivationStage.PADA_FORMED),
                explanation = "6.1.88: Vṛddhi substitution (${substitute.toDevanagari()}) for augment अ + ${rootVowel.devanagari}.",
            )
        }
        val at = numeralPair(context) ?: vrddhiPair(context) ?: (terms.size - 2)
        val leftTerm = terms[at]
        val rightTerm = terms[at + 1]

        val leftVarnas = leftTerm.varnas
        val rightVarnas = rightTerm.varnas
        val leftVowel = leftVarnas.last() as Svara
        val rightVowel = rightVarnas.first() as Svara
        val substitute = requireNotNull(Varnamala.getVrddhi(rightVowel))
        val replaced = context.replaceTermVarna(leftTerm.id, leftVarnas.lastIndex, substitute, sutra)
        val composed = replaced.deleteTermVarnas(rightTerm.id, 0, 1, sutra)
            .concatenateAfterInitialVowelCoalescence(leftTerm.id, rightTerm, sutra,
                transferDeferredDesignations = true,
                coalescedLeftVarnaIndices = leftVarnas.lastIndex until leftVarnas.lastIndex + substitute.size)

        return DerivationChange(
            state = composed.copy(stage = DerivationStage.PADA_FORMED),
            explanation = "6.1.88: Vṛddhi substitution (${substitute.toDevanagari()}) for ${leftVowel.devanagari} + ${rightVowel.devanagari}."
        )
    }

    /** अ or आ and an एच् at any boundary of a sentence. */
    private fun vrddhiPair(context: DerivationState): Int? = context.sentencePair(sutra) { left, right ->
        left in setOf(Svara.A, Svara.AA) && Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.EC, right)
    }?.first

    private fun internalPair(context: DerivationState) = context.findInternalVowelJunction { left, right ->
        left in setOf(Svara.A, Svara.AA) && Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.EC, right)
    }

    /** Two members anywhere in a numeral compound: त्र्यधिक + एकाधिक + शत, त्र्यधिकैकाधिकशत. 6.1.87 leaves them to this rule. */
    private fun numeralPair(context: DerivationState): Int? =
        (0 until context.terms.lastIndex).firstOrNull { isNumeralPair(context.terms[it], context.terms[it + 1]) }

    internal fun isNumeralPair(left: DerivationTerm, right: DerivationTerm): Boolean =
        left.compositionDomain == TermCompositionDomain.SANKHYA && right.compositionDomain == TermCompositionDomain.SANKHYA &&
            left.varnas.lastOrNull() in setOf(Svara.A, Svara.AA) &&
            right.varnas.firstOrNull()?.let { Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.EC, it) } == true

    private fun augmentRootPair(context: DerivationState): Int? {
        val engine = Ashtadhyayi.pratyaharaEngine
        return (0 until context.terms.lastIndex).firstOrNull { index ->
            val left = context.terms[index]
            val right = context.terms[index + 1]
            left.id == "at-agama" && left.kind == TermKind.AGAMA && left.varnas.singleOrNull() in setOf(Svara.A, Svara.AA) &&
                left.augmentTargetId == right.id && !left.mergeIntoAugmentTarget &&
                "1.1.46" in left.establishedBySutras && right.kind == TermKind.DHATU &&
                right.varnas.firstOrNull()?.let { engine.contains(Pratyahara.EC, it) } == true
        }
    }
}
