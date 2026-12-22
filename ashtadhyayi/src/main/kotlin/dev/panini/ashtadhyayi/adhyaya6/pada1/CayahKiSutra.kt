package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.21 चायः की: before यङ् the root चायृ (पूजानिशामनयोः) becomes की: चेकीयते, चेकीयेते, चेकीयन्ते (Kāśikā).
 */
object CayahKiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.21",
    text = "चायः की",
    hindiExplanation = "यङ् परे रहते चायृ धातु को की आदेश होता है: चेकीयते।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610021,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? = context.terms.zipWithNext().firstOrNull { (root, affix) ->
        root.kind == TermKind.DHATU && root.id != "abhyasa" && root.sourceDhatuId == "01.1023" && affix.upadesha == "यङ्" && affix.varnas.isNotEmpty() && !affix.itProcessingPending
    }?.first?.takeIf { sutra !in context.appliedSutras }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, 0, root.varnas.size, listOf(Vyanjana.KA, Svara.II), emptyMap(), sutra), "6.1.21 puts की for चाय् before यङ्.")
    }
}
