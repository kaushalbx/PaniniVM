package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.core.DhatuGana
import dev.panini.core.Linga
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.core.SanadiAffix
import dev.panini.derivation.matchesAffix
import dev.panini.derivation.hasCurrentAffix
import dev.panini.derivation.findInternalVowelJunction
import dev.panini.core.SupAffix
import dev.panini.derivation.HasMorphosyntax
import dev.panini.derivation.TermKind
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.replaceVarna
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
        if (augmentRootPair(context) != null) return true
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
        val leftTerm = terms[terms.size - 2]
        val rightTerm = terms.last()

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

    private fun internalPair(context: DerivationState) = context.findInternalVowelJunction { left, right ->
        left in setOf(Svara.A, Svara.AA) && Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.EC, right)
    }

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

object TasmacChasoNahPumsiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.103",
    text = "तस्माच्छसो नः पुंसि",
    hindiExplanation = "पुंसि शस् के सकार के स्थान पर नकार होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610103,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = setOf("8.2.66"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        context.stage == DerivationStage.PADA_FORMED &&
                HasMorphosyntax(
                    linga = Linga.PUMS,
                    vibhakti = Vibhakti.DVITIYA,
                    vacana = Vacana.BAHUVACANA,
                ).matches(context) &&
                context.droppedTerms.any { suffix ->
                    suffix.sourceSupAffix == SupAffix.SAS && suffix.droppedBySutra == "6.1.102" &&
                        suffix.mergedIntoTermId == context.terms.lastOrNull()?.id
                } && context.terms.lastOrNull()?.varnas?.let { varnas ->
                    varnas.lastOrNull() == Vyanjana.SA &&
                        varnas.getOrNull(varnas.lastIndex - 1) in setOf(Svara.AA, Svara.II, Svara.UU, Svara.RR, Svara.LL)
                } == true

    override fun apply(context: DerivationState): DerivationChange {
        val term = context.terms.last()
        return DerivationChange(
            state = context.replaceTermVarna(term.id, term.varnas.lastIndex, listOf(Vyanjana.NA), sutra)
                .copy(stage = DerivationStage.FINAL),
            explanation = "6.1.103 replaces final स् with न् after the lengthened stem in masculine accusative plural.",
        )
    }
}

object AmiPurvahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.107",
    text = "अमि पूर्वः",
    hindiExplanation = "अम् प्रत्यय के अच् के स्थान पर पूर्ववर्ण रहता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610107,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
    blocks = setOf("6.1.77", "6.1.87", "6.1.101", "6.1.102"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        context.stage in setOf(DerivationStage.PRATYAYA_SELECTED, DerivationStage.IT_PROCESSED,
            DerivationStage.ANGAKARYA, DerivationStage.PADA_FORMED) &&
            context.terms.getOrNull(context.terms.size - 2)?.varnas?.lastOrNull() is Svara &&
            context.terms.lastOrNull()?.let {
                it.hasCurrentAffix(SupAffix.AM) && it.itProcessingPhase == dev.panini.derivation.ItProcessingPhase.PROCESSED &&
                    it.varnas == listOf(Svara.A, Vyanjana.MA)
            } == true

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()
        val composed = context.deleteTermVarnas(affix.id, 0, 1, sutra)
            .concatenateAfterInitialVowelCoalescence(stem.id, affix, sutra)
        return DerivationChange(
            composed.copy(stage = DerivationStage.FINAL),
            "6.1.107 retains the preceding vowel before अम्."
        )
    }
}
