package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** Padas the caller marked as the imitation of an inarticulate sound (अव्यक्तानुकरण): a matter of meaning. */
private fun isAnukarana(state: DerivationState, term: DerivationTerm) =
    state.samjnas.any { it.targetId == term.id && it.samjna == Samjna.AVYAKTANUKARANA }

/**
 * An imitation spoken twice (8.1.4 / 8.1.12 dvirvacana; 8.1.2 तस्य परमाम्रेडितम्): the pada is two identical
 * halves, the second of which is the āmreḍita (पटत्पटत्).
 */
internal fun isAmreditaAnukarana(term: DerivationTerm): Boolean {
    val varnas = term.varnas
    return varnas.size >= 2 && varnas.size % 2 == 0 && varnas.subList(0, varnas.size / 2) == varnas.subList(varnas.size / 2, varnas.size)
}

private fun isIti(term: DerivationTerm) = term.surface == "इति" && term.varnas.firstOrNull() == Svara.I

private fun boundary(state: DerivationState, sutra: String, amredita: Boolean): Pair<DerivationTerm, DerivationTerm>? {
    if (state.stage == DerivationStage.FINAL) return null
    for (index in 0 until state.terms.lastIndex) {
        val left = state.terms[index]
        val right = state.terms[index + 1]
        if (!isAnukarana(state, left) || !isIti(right)) continue
        if (left.varnas.takeLast(2) != listOf(Svara.A, Vyanjana.TA)) continue
        if (isAmreditaAnukarana(left) != amredita) continue
        if (state.isBlockedAtBoundary(sutra, left.id, right.id)) continue
        return left to right
    }
    return null
}

/**
 * 6.1.98 अव्यक्तानुकरणस्यात इतौ: the अत् of an imitation of an inarticulate sound, before इति, and that इ take the
 * following vowel as one substitute (पररूप). Kāśikā: पटत् + इति = पटिति, घटत् + इति = घटिति. The single इ is
 * written on the left pada (6.1.85 अन्तादिवच्च), so the ट् before it is not pada-final and 8.2.39 does not act.
 */
object AvyaktanukaranasyaAtaItauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.98", text = "अव्यक्तानुकरणस्यात इतौ",
    hindiExplanation = "अव्यक्त ध्वनि के अनुकरण के अत् और इति के इ के स्थान पर पररूप एकादेश होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610098,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override fun matches(context: DerivationState) = boundary(context, sutra, amredita = false) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (left, right) = requireNotNull(boundary(context, sutra, amredita = false))
        val state = context.replaceTermVarnaRange(left.id, left.varnas.size - 2, 2, listOf(Svara.I), emptyMap(), sutra)
            .deleteTermVarnas(right.id, 0, 1, sutra)
        return DerivationChange(state, "6.1.98: पररूप of अत् and इ — ${left.surface} + इति.")
    }
}

/**
 * 6.1.99 नाम्रेडितस्यान्त्यस्य तु वा: 6.1.98 does not apply to an āmreḍita; only its final त् optionally takes the
 * following इ as pararūpa, after which 6.1.87 joins अ + इ. Kāśikā: पटत्पटेति; otherwise पटत्पटदिति.
 */
object NamreditasyaAntyasyaTuVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.99", text = "नाम्रेडितस्यान्त्यस्य तु वा",
    hindiExplanation = "आम्रेडित अनुकरण के अत् को पररूप नहीं होता, परन्तु अन्त्य त् को विकल्प से पररूप होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610099,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override fun matches(context: DerivationState) = boundary(context, sutra, amredita = true) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (left, _) = requireNotNull(boundary(context, sutra, amredita = true))
        // त् + इ → इ: the substitute is the following इ itself, so only the त् goes.
        val state = context.deleteTermVarnas(left.id, left.varnas.lastIndex, 1, sutra)
        return DerivationChange(state, "6.1.99: pararūpa of the final त् of the āmreḍita ${left.surface} before इति.")
    }
}

/**
 * 6.1.100 नित्यमाम्रेडिते डाचि: before an āmreḍita followed by डाच्, the त् of the अत् before it takes the following
 * sound as pararūpa, always. Kāśikā: पटत् + पटत् + डाच् → पटपटा करोति. Here the doubled imitation is one term, so
 * the त् closing its first half gives way to the प that opens the āmreḍita.
 */
object NityamAmrediteDaciSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.100", text = "नित्यमाम्रेडिते डाचि",
    hindiExplanation = "डाच् परक आम्रेडित परे होने पर अत् के तकार को नित्य पररूप होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610100,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun target(state: DerivationState): DerivationTerm? {
        val index = state.terms.indexOfFirst { it.upadesha == "डाच्" }
        val stem = state.terms.getOrNull(index - 1) ?: return null
        if (!isAnukarana(state, stem) || !isAmreditaAnukarana(stem)) return null
        val half = stem.varnas.size / 2
        return stem.takeIf { stem.varnas.subList(half - 2, half) == listOf(Svara.A, Vyanjana.TA) }
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(target(context))
        val half = stem.varnas.size / 2
        return DerivationChange(context.deleteTermVarnas(stem.id, half - 1, 1, sutra),
            "6.1.100: pararūpa of the त् before the āmreḍita and डाच्.")
    }
}
