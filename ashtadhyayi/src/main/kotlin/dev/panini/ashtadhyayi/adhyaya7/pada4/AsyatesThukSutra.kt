package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.17 अस्यतेस्थुक्: आस्थत्, आस्थताम्, आस्थन् (Kāśikā).
 */
object AsyatesThukSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.17",
    text = "अस्यतेस्थुक्",
    hindiExplanation = "अस् (असुँ) को अङ् परे थुक् आगम होता है: आस्थत्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740017,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState) = context.beforeAng()?.takeIf { it.sourceDhatuId == "04.0106" && it.varnas.last() == Vyanjana.SA }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, root.varnas.lastIndex, 1, listOf(Vyanjana.SA, Vyanjana.THA), emptyMap(), sutra), "7.4.17 adds थुक् to अस् before अङ्.")
    }
}
