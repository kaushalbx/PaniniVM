package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.38 वा ल्यपि: before ल्यप् the roots of 6.4.37 lose their nasal, those in म् optionally and the others always (व्यवस्थितविभाषा): प्रयत्य or
 * प्रयम्य, प्रणत्य or प्रणम्य, but प्रहत्य, प्रमत्य, प्रतत्य (Kāśikā).
 */
object VaLyapiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.38",
    text = "वा ल्यपि",
    hindiExplanation = "ल्यप् परे रहते अनुदात्तोपदेश आदि धातुओं के अनुनासिक का लोप होता है, मकारान्त में विकल्प से: प्रमत्य, प्रणत्य, प्रणम्य।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640038,
    role = SutraRole.Apavada,
    action = SutraAction.LOPA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val roots = setOf("यमँ", "रमँ", "रमुँ", "णमँ", "गमॢँ", "हनँ", "मनँ", "वनँ", "तनुँ", "षणुँ", "क्षणुँ", "क्षिणुँ", "ऋणुँ", "तृणुँ", "घृणुँ", "वनुँ", "मनुँ")
    private const val KEPT = "6.4.38:na"

    override val hasAlternatives = true

    /** Not after a णि, which 6.4.51 has dropped but which still stands between (1.1.56): प्रमान्य. */
    private fun root(context: DerivationState): DerivationTerm? = if ("6.4.51" in context.appliedSutras) null else context.terms.zipWithNext().firstOrNull { (root, affix) ->
        root.kind == TermKind.DHATU && affix.matchesAffix(KrtAffix.LYAP) && !affix.itProcessingPending && KEPT !in root.establishedBySutras &&
            root.varnas.lastOrNull() in setOf(Vyanjana.NA, Vyanjana.MA, Vyanjana.NNA) }?.first
        ?.takeIf { root -> root.sourceDhatuId?.startsWith("10.") != true && root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } in roots }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val root = requireNotNull(root(state))
        val dropped = DerivationChange(state.deleteTermVarnas(root.id, root.varnas.lastIndex, 1, sutra), "6.4.38 drops the nasal of ${root.surface} before ल्यप्.")
        if (root.varnas.last() != Vyanjana.MA) return listOf(dropped)
        return listOf(DerivationChange(state.replaceTerm(root.id, root.copy(establishedBySutras = root.establishedBySutras + KEPT)), "6.4.38 is optional for a root in म्: ${root.surface} keeps it."), dropped)
    }
}
