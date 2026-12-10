package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

private fun hasSamjna(state: DerivationState, term: DerivationTerm, samjna: Samjna) =
    state.samjnas.any { it.targetId == term.id && it.samjna == samjna }

/** Pluta and not pragṛhya: a pragṛhya keeps its prakṛtibhāva and audible pluti (Kāśikā: अग्नी३ इति, वायू३ इति). */
private fun plutaBoundary(state: DerivationState, accept: (DerivationTerm, DerivationTerm) -> Boolean): DerivationTerm? {
    if (state.stage == DerivationStage.FINAL) return null
    for (index in 0 until state.terms.lastIndex) {
        val left = state.terms[index]
        val right = state.terms[index + 1]
        if (!hasSamjna(state, left, Samjna.Phono.PLUTA) || hasSamjna(state, left, Samjna.PRAGRHYA)) continue
        if (right.varnas.firstOrNull() !is Svara || !accept(left, right)) continue
        return left
    }
    return null
}

private fun DerivationState.asNonPluta(term: DerivationTerm) =
    copy(samjnas = samjnas - SamjnaAssignment(term.id, Samjna.Phono.PLUTA))

/**
 * 6.1.129 अप्लुतवदुपस्थिते: before the upasthita, the anārṣa इति that sets a word apart in its own form, a pluta
 * is treated as not pluta, so 6.1.125 gives no prakṛtibhāva. Kāśikā: सुश्लोक३ इति → सुश्लोकेति, सुमङ्गल३ इति →
 * सुमङ्गलेति. ई३ is left to the option of 6.1.130 (उभयत्रविभाषा).
 */
object AplutavadUpasthiteSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.129", text = "अप्लुतवदुपस्थिते",
    hindiExplanation = "अनार्ष इति (उपस्थित) परे होने पर प्लुत अप्लुत के समान होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610129,
    role = SutraRole.Atidesha, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun target(state: DerivationState) =
        plutaBoundary(state) { left, right -> right.surface == "इति" && left.varnas.lastOrNull() != Svara.II }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val left = requireNotNull(target(context))
        return DerivationChange(context.asNonPluta(left), "6.1.129: ${left.surface}३ before upasthita इति is as if not pluta.")
    }
}

/**
 * 6.1.130 ई३ चाक्रवर्मणस्य: in Cākravarmaṇa's view a pluta ई before a vowel is optionally as if not pluta, before
 * the upasthita इति and elsewhere alike. Kāśikā: अस्तु हीत्यब्रूताम् / अस्तु ही३ इत्यब्रूताम्; चिनु हीदम् / चिनु ही३ इदम्.
 * The Kāśikā adds ईकारादन्यत्र अप्ययम् अप्लुतवद्भाव इष्यते: other plutas too, as वशा३ इयम् / वशेयम्. Before इति a
 * non-ई pluta is already as if not pluta by 6.1.129, so the option covers it only before other vowels.
 */
object IiCakravarmanasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.130", text = "ई३ चाक्रवर्मणस्य",
    hindiExplanation = "चाक्रवर्मण के मत में अच् परे होने पर प्लुत ई विकल्प से अप्लुत के समान होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610130,
    role = SutraRole.Atidesha, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun target(state: DerivationState) = plutaBoundary(state) { left, right -> left.varnas.lastOrNull() == Svara.II || right.surface != "इति" }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val left = requireNotNull(target(context))
        return DerivationChange(context.asNonPluta(left), "6.1.130: ${left.surface}३ is optionally as if not pluta (Cākravarmaṇa).")
    }
}
