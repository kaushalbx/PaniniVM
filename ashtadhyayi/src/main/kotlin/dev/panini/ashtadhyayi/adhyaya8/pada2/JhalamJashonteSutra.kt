package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.adhyaya1.pada1.SthaneAntaratamahSutra
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.ItDesignationRemap
import dev.panini.derivation.TermKind
import dev.panini.derivation.WholeAffixDesignationPolicy
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 8.2.39: jhalāṃ jaśo'nte.
 * At the end of a pada (word), jhal sounds (stops and fricatives)
 * are replaced by jaś sounds (voiced unaspirated stops).
 */
object JhalamJashonteSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.39",
    text = "झलां जशोऽन्ते",
    hindiExplanation = "पदान्त में झल् वर्णों के स्थान पर जश् आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820039,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = dev.panini.sutra.SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (externalPadaTarget(context) != null || svadiPadaTarget(context) != null) return true
        // Must be a Pada (per 1.4.14)
        val internal = internalSankhyaTerm(context)
        if (isSankhyaCompound(context) && internal == null) return false
        val lastTerm = internal ?: context.terms.lastOrNull() ?: return false
        val finalConsonant = getFinalConsonant(lastTerm) ?: return false
        if (finalConsonant == Vyanjana.SA) return false
        if (finalConsonant in jash) return false
        val engine = Ashtadhyayi.pratyaharaEngine
        return engine.contains(Pratyahara.JHAL, finalConsonant)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val lastTerm = externalPadaTarget(context) ?: svadiPadaTarget(context) ?: internalSankhyaTerm(context) ?: context.terms.last()
        val finalConsonant = requireNotNull(getFinalConsonant(lastTerm))

        // Use 1.1.50 logic to pick the best voiced substitute
        val substitute = requireNotNull(SthaneAntaratamahSutra.selectBest(finalConsonant, jash))
        val result = lastTerm.varnas.dropLast(1) + substitute

        val changed = if (lastTerm.kind in setOf(TermKind.PRATYAYA, TermKind.AGAMA, TermKind.AUGMENT)) {
            val remaps = (lastTerm.itDesignations + lastTerm.deferredItDesignations).map { designation ->
                ItDesignationRemap(
                    designation.start, designation.endExclusive,
                    designation.start, designation.endExclusive,
                    newVarnaIndices = designation.varnaIndices,
                )
            }
            context.replaceWholeAffix(
                id = lastTerm.id,
                varnas = result,
                sutra = sutra,
                policy = WholeAffixDesignationPolicy.PreserveAndRemap(remaps),
            ).addVarnaSubstitution(lastTerm.id, finalConsonant, listOf(substitute), sutra)
        } else {
            context.replaceTermVarna(lastTerm.id, lastTerm.varnas.lastIndex, listOf(substitute), sutra)
        }

        return DerivationChange(
            state = changed.copy(stage = DerivationStage.FINAL),
            explanation = "8.2.39: Voiced the final consonant $finalConsonant to $substitute."
        )
    }

    private fun getFinalConsonant(term: dev.panini.derivation.DerivationTerm): Vyanjana? = term.varnas.lastOrNull() as? Vyanjana

    /** Pada-final jaś precedes later khar devoicing too; intervening rules such
     * as 8.3.29 inspect the voiced occurrence before 8.4.55 applies. */
    private fun externalPadaTarget(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (left, right) ->
        val final = getFinalConsonant(left)
        left.formedPadaRupa != null && right.formedPadaRupa != null &&
            context.samjnas.any { it.targetId == left.id && it.samjna == Samjna.PADA } &&
            final != null && final != Vyanjana.SA && final !in jash &&
            Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.JHAL, final) &&
            right.varnas.isNotEmpty()
    }?.first


    /** 1.4.17 स्वादिष्वसर्वनामस्थाने makes the stem a pada before a non-sarvanāmasthāna svādi affix, so its final jhal
     * is padānta too: षष् + सुप् → षड् + सु → (8.4.55) षट्सु, not 8.2.41 षक्षु, which is asiddha to this sūtra. */
    private fun svadiPadaTarget(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (left, right) ->
        val final = getFinalConsonant(left)
        left.kind == TermKind.PRATIPADIKA &&
            context.samjnas.any { it.targetId == left.id && it.samjna == Samjna.PADA } &&
            final != null && final != Vyanjana.SA && final !in jash &&
            Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.JHAL, final) &&
            right.varnas.isNotEmpty()
    }?.first

    /** The first member of a numeral compound still to be changed, so त्रिंशदधिकषट्सहस्र has both: a done or an unfit one is passed. */
    private fun internalSankhyaTerm(context: DerivationState) = context.terms.firstOrNull { term ->
        val final = getFinalConsonant(term)
        term != context.terms.last() && context.samjnas.any { it.targetId == term.id && it.samjna == Samjna.SANKHYA } &&
            final != null && final != Vyanjana.SA && final !in jash && Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.JHAL, final)
    }

    private fun isSankhyaCompound(context: DerivationState): Boolean = context.terms.size > 1 &&
        context.terms.all { term -> context.samjnas.any { it.targetId == term.id && it.samjna == Samjna.SANKHYA } }

    private val jash = setOf(Vyanjana.JA, Vyanjana.BA, Vyanjana.GA, Vyanjana.DDA, Vyanjana.DA)
}
