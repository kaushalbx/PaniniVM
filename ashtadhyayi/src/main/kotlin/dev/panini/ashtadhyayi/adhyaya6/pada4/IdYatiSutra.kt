package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.65 ईद्यति: before यत् the आ of a root is ई, which 7.3.84 then makes ए: देयम्, धेयम्, हेयम्, स्तेयम् (Kāśikā).
 */
object IdYatiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.65",
    text = "ईद्यति",
    hindiExplanation = "यत् परे रहते आकारान्त धातु के आ को ई होता है, फिर गुण: देयम्, हेयम्।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640065,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? = context.terms.zipWithNext().firstOrNull { (root, affix) ->
        root.kind == TermKind.DHATU && root.sourceDhatuId != "02.0068" && root.varnas.lastOrNull() == Svara.AA && affix.matchesAffix(KrtAffix.YAT) && !affix.itProcessingPending }?.first

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.II), sutra), "6.4.65 puts ई for the आ of ${root.surface} before यत्.")
    }
}
