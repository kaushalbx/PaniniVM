package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.26 रञ्जेश्च: रजति, रजतः, रजन्ति (Kāśikā); before श्यन् 6.4.24 does the same (रज्यति).
 */
object RanjeshCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.26",
    text = "रञ्जेश्च",
    hindiExplanation = "रञ्ज् की उपधा के न् का शप् परे लोप होता है: रजति।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640026,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.sourceDhatuId == "01.1154" && it.varnas.size == 4 && it.varnas[2] in setOf(Vyanjana.NA, Vyanjana.NYA) }
        return context.terms.getOrNull(index)?.takeIf { context.terms.getOrNull(index + 1)?.let { next -> next.id == "shap" && next.varnas.isNotEmpty() } == true }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.deleteTermVarnas(requireNotNull(root(context)).id, 2, 1, sutra), "6.4.26 drops the न् of रञ्ज् before शप्.")
}
