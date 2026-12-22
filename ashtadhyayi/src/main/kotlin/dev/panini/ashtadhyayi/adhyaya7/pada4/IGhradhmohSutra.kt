package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.31 ई घ्राध्मोः: before यङ् the आ of घ्रा and ध्मा is ई: जेघ्रीयते, देध्मीयते (Kāśikā).
 */
object IGhradhmohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.31",
    text = "ई घ्राध्मोः",
    hindiExplanation = "यङ् परे रहते घ्रा और ध्मा के आ को ई होता है: जेघ्रीयते, देध्मीयते।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740031,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? = context.terms.zipWithNext().firstOrNull { (root, affix) ->
        root.sourceDhatuId in setOf("01.1075", "01.1076") && root.varnas.lastOrNull() == Svara.AA && affix.upadesha == "यङ्" &&
            affix.varnas.firstOrNull() == Vyanjana.YA && !affix.itProcessingPending }?.first

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.II), sutra), "7.4.31 puts ई for the आ of ${root.surface} before यङ्.")
    }
}
