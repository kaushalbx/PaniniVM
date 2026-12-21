package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.80 धिन्विकृण्व्योर च: धिनोति, कृणोति. The अ put for the व् is lost by 6.4.48 and still counts (1.1.57), so the root takes no guṇa (Kāśikā).
 */
object DhinvikrnvyorACaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.80",
    text = "धिन्विकृण्व्योर च",
    hindiExplanation = "धिन्व् और कृण्व् से उ प्रत्यय होता है और उनके अन्त्य को अ आदेश होता है: धिनोति, कृणोति।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 1,
    optional = false,
    kramaValue = 310080,
    role = SutraRole.Apavada,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    blocks = setOf("3.1.68"),
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        if (context.hasSanadyantaDhatu() || context.hasArdhadhatukaTing() || context.isBhavaKarman()) return null
        if (context.terms.last().sourceTingAffix == null || context.allEffectiveTerms.any { it.upadesha == "उ" || it.upadesha == "शप्" }) return null
        return context.terms.firstOrNull { it.kind == TermKind.DHATU && it.sourceDhatuId in setOf("01.0677", "01.0682") && it.varnas.takeLast(2).last() == Vyanjana.VA }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        val u = DerivationTerm("tanadi-u", "उ", TermKind.PRATYAYA, upadesha = "उ", createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)
        // अ for the व्, and its lopa (6.4.48) with it, leave कृण्, धिन्.
        return DerivationChange(context.deleteTermVarnas(root.id, root.varnas.lastIndex, 1, sutra).insertBeforeTingOrLingAugment(u),
            "3.1.80 introduces उ after the root, whose व् is replaced by अ and then lost.")
    }
}
