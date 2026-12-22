package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.55 आप्ज्ञप्यृधामीत्: before a स्-initial सन् the vowel of आप्, ज्ञपि and ऋध् is ई, and by 7.4.58 there is no abhyāsa: ईप्सति, ज्ञीप्सति (its णि is
 * dropped), ईर्त्सति; but with इट् जिज्ञपयिषति, अर्दिधिषति (Kāśikā).
 */
object ApJnapyrdhamItSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.55",
    text = "आप्ज्ञप्यृधामीत्",
    hindiExplanation = "सकारादि सन् परे रहते आप्, ज्ञपि और ऋध् के अच् को ई होता है: ईप्सति, ज्ञीप्सति, ईर्त्सति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740055,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val roots = setOf("05.0016", "10.0118", "04.0160", "05.0027")

    private fun root(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.upadesha == "सन्" && it.kind == TermKind.PRATYAYA && !it.itProcessingPending }
        if (index < 1 || context.terms[index].varnas.firstOrNull() != Vyanjana.SA || sutra in context.appliedSutras) return null
        // Not where सन् has, or may still take, its इट्: अर्दिधिषति, जिज्ञपयिषति.
        if (context.allEffectiveTerms.any { it.id == "it-agama" } || dev.panini.ashtadhyayi.adhyaya7.pada2.SanivantardhaSutra.matches(context) ||
            dev.panini.ashtadhyayi.adhyaya7.pada2.SanivantardhaSutra.decided(context.terms[index]) == true) return null
        return context.terms.take(index).lastOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }?.takeIf { it.sourceDhatuId in roots }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        val at = root.varnas.indexOfFirst { it is Svara }
        // ऋ is replaced with ई and its र् (1.1.51).
        val long = context.replaceTermVarnaRange(root.id, at, 1, if (root.varnas[at] == Svara.R) listOf(Svara.II, Vyanjana.RA) else listOf(Svara.II), emptyMap(), sutra)
        // Its णि goes first by 6.4.51 (पूर्वविप्रतिषेधेन, Kāśikā).
        val ni = long.terms.firstOrNull { it.matchesAffix(SanadiAffix.NIC) }
        return DerivationChange((if (ni == null) long else long.removeTerm(ni.id, sutra)).copy(stage = maxOf(context.stage, DerivationStage.ANGAKARYA)), "7.4.55 puts ई for the vowel of ${root.surface} before सन्.")
    }
}
