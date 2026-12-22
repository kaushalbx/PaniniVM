package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.56 दम्भ इच्च: before a स्-initial सन् the अ of दम्भ् is इ or ई, with no abhyāsa (7.4.58): धिप्सति, धीप्सति; but दिदम्भिषति (Kāśikā). The सन्
 * is kit by 1.2.10, so the nasal goes (6.4.24).
 */
object DambhaIccaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.56",
    text = "दम्भ इच्च",
    hindiExplanation = "सकारादि सन् परे रहते दम्भ् के अच् को इ और ई होता है: धिप्सति, धीप्सति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740056,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val roots = setOf("05.0026")

    override val hasAlternatives = true

    private fun root(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.upadesha == "सन्" && it.kind == TermKind.PRATYAYA && !it.itProcessingPending }
        if (index < 1 || context.terms[index].varnas.firstOrNull() != Vyanjana.SA || sutra in context.appliedSutras) return null
        // Not where सन् has, or may still take, its इट्: अर्दिधिषति, जिज्ञपयिषति.
        if (context.allEffectiveTerms.any { it.id == "it-agama" } || dev.panini.ashtadhyayi.adhyaya7.pada2.SanivantardhaSutra.matches(context) ||
            dev.panini.ashtadhyayi.adhyaya7.pada2.SanivantardhaSutra.decided(context.terms[index]) == true) return null
        return context.terms.take(index).lastOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }?.takeIf { it.sourceDhatuId in roots }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val root = requireNotNull(root(state))
        return listOf(Svara.I, Svara.II).map { vowel ->
            DerivationChange(state.replaceTermVarnaRange(root.id, 1, root.varnas.size - 2, listOf(vowel), emptyMap(), sutra).copy(stage = maxOf(state.stage, DerivationStage.ANGAKARYA)),
                "7.4.56 puts ${vowel.devanagari} for the अ of दम्भ् before सन्.")
        }
    }
}
