package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya6.pada4.saidWithMang
import dev.panini.ashtadhyayi.adhyaya6.pada4.upasargaWaitsForLyap
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermCompositionDomain
import dev.panini.core.SanadiAffix
import dev.panini.derivation.matchesAffix
import dev.panini.derivation.hasCurrentAffix
import dev.panini.derivation.findInternalVowelJunction
import dev.panini.derivation.TermKind
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varnamala
import dev.panini.shiksha.firstVarna
import dev.panini.shiksha.lastVarna
import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.toDirgha
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.1.101: akaḥ savarṇe dīrghaḥ. Adjacent homogeneous vowels combine into a single long vowel.
 * Vārttikas: `RtiRVaVacanamVartika`, `LtiLVaVacanamVartika`.
 */
object SavarnaDirghaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.101",
    text = "अकः सवर्णे दीर्घः",
    hindiExplanation = "अक् प्रत्याहार के स्वर के बाद उसी सवर्ण का स्वर आए तो दोनों के स्थान पर दीर्घ स्वर होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610101,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        // The अट् or आट् of लङ् comes before यक् joins the ending: ऐज्यन्त.
        if (context.terms.any { it.upadesha == "यक्" } && context.effectiveContext.rupa.lakara == Lakara.LANG && !context.saidWithMang() && context.allEffectiveTerms.none { it.id == "at-agama" }) return false
        if (context.stage == DerivationStage.INITIAL || context.stage == DerivationStage.PRATYAYA_SELECTED) return false
        // Before चङ् the root is doubled first (6.1.11): अदधन्.
        if (context.terms.any { it.upadesha == "चङ्" } && context.terms.none { it.id == "abhyasa" }) return false
        if (internalPair(context) != null) return true
        if (context.terms.size < 2) return false
        val (leftIndex, rightIndex) = targetPair(context) ?: return false
        if (context.isBlockedAtBoundary(sutra, context.terms[leftIndex].id, context.terms[rightIndex].id)) return false
        val leftTerm = context.terms[leftIndex]
        if (context.upasargaWaitsForLyap(leftTerm)) return false
        if (leftIndex > 0 && leftTerm.id == "shap") {
            val previous = context.terms[leftIndex - 1]
            val previousFinal = previous.varnas.lastOrNull()
            if (previous.matchesAffix(SanadiAffix.NIC) && previousFinal != null &&
                Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.EC, previousFinal)
            ) return false
        }
        if (leftTerm.id == "shap" && context.terms.any { it.kind == TermKind.DHATU && it.gana == DhatuGana.ADADI }) return false
        // The लोट् झि ending is read only once it has become अन्तु (7.1.3, 3.4.86): या + अन्तु is यान्तु.
        if (context.effectiveContext.rupa.lakara == Lakara.LOT &&
            context.terms.last().hasCurrentAffix(dev.panini.core.TingAffix.JHI) &&
            context.terms.last().varnas.firstOrNull() == dev.panini.shiksha.Vyanjana.JHA) return false
        val left = leftTerm.varnas.lastOrNull() ?: return false
        val right = context.terms[rightIndex].varnas.firstOrNull() ?: return false

        val engine = Ashtadhyayi.pratyaharaEngine
        return engine.contains(Pratyahara.AK, left) &&
            engine.contains(Pratyahara.AK, right) &&
            Varnamala.areSavarna(left, right)
    }

    override fun apply(context: DerivationState): DerivationChange {
        internalPair(context)?.let { (term, index) ->
            val vowel = term.varnas[index] as Svara
            val replacement = if (vowel in setOf(Svara.L, Svara.LL)) Svara.RR else vowel.toDirgha()
            return DerivationChange(context.replaceTermVarnaRange(term.id, index, 2, listOf(replacement),
                mapOf(0 to 0), sutra).let { it.replaceTerm(term.id, it.terms.single { t -> t.id == term.id }.copy(pendingBaseComposition = null)) }
                .copy(stage = DerivationStage.PADA_FORMED),
                "6.1.101 coalesces adjacent internal savarṇa vowels, preserving the containing term.")
        }
        abhyasaPair(context)?.let { index ->
            val abhyasa = context.terms[index]
            val root = context.terms[index + 1]
            val long = (abhyasa.varnas.last() as Svara).toDirgha()
            val withoutAbhyasaVowel = context.replaceTermVarna(abhyasa.id, abhyasa.varnas.lastIndex, emptyList(), sutra)
            // आ + आर् (vṛddhi of ऋ): the root already begins with the long vowel that stands for both.
            return DerivationChange(if (root.varnas.first() == long) withoutAbhyasaVowel
                else withoutAbhyasaVowel.replaceTermVarna(root.id, 0, listOf(long), sutra),
                "6.1.101 joins the abhyāsa vowel and the root vowel into one long vowel.")
        }
        val terms = context.terms
        val (leftIndex, rightIndex) = requireNotNull(targetPair(context))
        val leftTerm = terms[leftIndex]
        val rightTerm = terms[rightIndex]

        val leftVowel = requireNotNull(leftTerm.varnas.lastOrNull() as? Svara)
        val substitute = listOf(if (leftVowel in setOf(Svara.L, Svara.LL)) Svara.RR else leftVowel.toDirgha())
        val isBeginningAugment = leftTerm.kind == TermKind.AGAMA &&
            !leftTerm.mergeIntoAugmentTarget &&
            leftTerm.augmentTargetId == rightTerm.id &&
            "1.1.46" in leftTerm.establishedBySutras

        val rightVarnas = rightTerm.varnas
        if (!isBeginningAugment) {
            val lengthened = if (substitute.single() == leftVowel) context else
                context.replaceTermVarna(leftTerm.id, leftTerm.varnas.lastIndex, substitute, sutra)
            val composed = lengthened.deleteTermVarnas(rightTerm.id, 0, 1, sutra)
                .concatenateAfterInitialVowelCoalescence(leftTerm.id, rightTerm, sutra)
            return DerivationChange(
                state = composed.copy(stage = DerivationStage.PADA_FORMED),
                explanation = "6.1.101: Savarṇa Dīrgha substitution (${substitute.toDevanagari()}) for $leftVowel + ${rightVarnas.first()}.",
            )
        }
        val lengthened = if (substitute.single() == leftVowel) context else
            context.replaceTermVarna(leftTerm.id, leftTerm.varnas.lastIndex, substitute, sutra)
        val composed = lengthened.deleteTermVarnas(rightTerm.id, 0, 1, sutra)
            .concatenatePrecedingAugment(rightTerm.id, leftTerm.id, sutra)

        return DerivationChange(
            state = composed.copy(stage = DerivationStage.PADA_FORMED),
            explanation = "6.1.101: Savarṇa Dīrgha substitution (${substitute.toDevanagari()}) " +
                "for $leftVowel + ${rightVarnas.first()}."
        )
    }

    /** उ + उच् + अतुस्: a vowel-final abhyāsa and a vowel-initial root meet inside the word (ऊचतुः, ईजुः). */
    private fun abhyasaPair(context: DerivationState): Int? = context.terms.indices.firstOrNull { index ->
        // Before an apit ending (णल्, थल्) the root still takes guṇa (7.3.86): इ + इष् waits to become इ + एष्, then
        // 6.4.78 gives इयेष. Only before a kit ending (1.2.5) do the two vowels meet unchanged: ईषतुः.
        val ending = context.terms.lastOrNull()
        val abhyasaFinal = context.terms[index].takeIf { it.id == "abhyasa" }?.varnas?.lastOrNull()
        if (abhyasaFinal in setOf(Svara.I, Svara.U) && (ending == null || ending.kind != TermKind.PRATYAYA || ending.id == "lit" ||
            !(ending.hasEffectiveMarker(dev.panini.core.ItMarker.KIT) || "1.2.5" in ending.establishedBySutras))) return@firstOrNull false
        val left = context.terms[index].takeIf { it.id == "abhyasa" }?.varnas?.lastOrNull()
        val right = context.terms.getOrNull(index + 1)?.takeIf { it.kind == TermKind.DHATU }?.varnas?.firstOrNull()
        left != null && right != null && Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.AK, left) &&
            Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.AK, right) && Varnamala.areSavarna(left, right)
    }

    private fun internalPair(context: DerivationState): Pair<dev.panini.derivation.DerivationTerm, Int>? {
        val engine = Ashtadhyayi.pratyaharaEngine
        return context.findInternalVowelJunction { left, right ->
            engine.contains(Pratyahara.AK, left) && engine.contains(Pratyahara.AK, right) && Varnamala.areSavarna(left, right)
        }
    }

    private fun targetPair(context: DerivationState): Pair<Int, Int>? {
        // The आ of the root and the अ of शप्, which the ending still follows: गाते.
        context.terms.indices.firstOrNull { i -> context.terms[i].let { it.kind == TermKind.DHATU && it.id != "abhyasa" && (it.gana == DhatuGana.BHVADI || "2.4.76" in context.appliedSutras) && it.varnas.lastOrNull() == Svara.AA } &&
            context.terms.getOrNull(i + 1)?.let { it.id == "shap" && it.varnas == listOf(Svara.A) } == true }?.let { return it to it + 1 }
        if (context.terms.size < 2) return null
        // An upasarga with its root: प्र + अत् is प्रात्.
        context.terms.indices.firstOrNull { i -> context.terms[i].id == "upasarga_1" && context.terms.getOrNull(i + 1)?.let { next -> next.kind == TermKind.DHATU && next.varnas.isNotEmpty() &&
            context.terms[i].varnas.lastOrNull()?.let { left -> Varnamala.areSavarna(left, next.varnas.first()) } == true } == true }?.let { return it to it + 1 }
        abhyasaPair(context)?.let { return it to it + 1 }
        context.terms.indices.firstOrNull { index ->
            index > 0 && context.terms[index].feminineTargetId == context.terms[index - 1].id &&
                context.terms[index].varnas == listOf(Svara.AA) && !context.terms[index].itProcessingPending
        }?.let { return it - 1 to it }
        context.terms.indices.firstOrNull { index ->
            if (index == context.terms.lastIndex) return@firstOrNull false
            val augment = context.terms[index + 1]
            augment.kind == TermKind.AGAMA &&
                !augment.mergeIntoAugmentTarget &&
                augment.augmentTargetId != null &&
                "1.1.46" in augment.establishedBySutras &&
                (augment.varnas.firstOrNull() == Svara.AA ||
                    // The अट् of 3.4.94 after a root in आ: ददात्.
                    augment.id == "let-at-agama" && context.terms[index].let { it.kind == TermKind.DHATU && it.varnas.lastOrNull() == Svara.AA })
        }?.let { return it to it + 1 }
        if (context.terms.size > 2 && context.terms.all { it.compositionDomain == TermCompositionDomain.SANKHYA }) {
            return (0 until context.terms.lastIndex).firstOrNull { index ->
                // Vowels only: the ष् ष of षष् + षष्टि are savarṇa too, but not अक्.
                val left = context.terms[index].varnas.lastOrNull() as? Svara ?: return@firstOrNull false
                val right = context.terms[index + 1].varnas.firstOrNull() ?: return@firstOrNull false
                Varnamala.areSavarna(left, right)
            }?.let { it to it + 1 }
        }
        context.sentencePair(sutra) { left, right -> Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.AK, left) && Varnamala.areSavarna(left, right) }?.let { return it }
        return (context.terms.lastIndex - 1) to context.terms.lastIndex
    }
}
