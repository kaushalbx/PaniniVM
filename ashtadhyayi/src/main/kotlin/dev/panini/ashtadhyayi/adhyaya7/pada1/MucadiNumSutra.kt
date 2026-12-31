package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.adhyaya7.pada3.rootBefore
import dev.panini.ashtadhyayi.adhyaya7.pada3.notYetApplied
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.1.59: शे मुचादीनाम्. मुञ्चति, लुम्पति, सिञ्चति, विन्दति, लिम्पति, कृन्तति, खिन्दति, पिंशति. */
object MucadiNumSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.59",
    text = "शे मुचादीनाम्",
    hindiExplanation = "मुच् आदि धातुओं को श परे नुम् होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710059,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val stems = mapOf("मुच्" to "मुञ्च्", "लुप्" to "लुम्प्", "विद्" to "विन्द्", "लिप्" to "लिम्प्",
        "सिच्" to "सिञ्च्", "कृत्" to "कृन्त्", "खिद्" to "खिन्द्", "पिश्" to "पिंश्")
        .map { (root, stem) -> root.toVarnas() to stem.toVarnas() }.toMap()
    /** शे तृम्फादीनामुपसंख्यानं कर्तव्यम् (vārttika): the nasal that 6.4.24 has dropped is put back: दृम्फति, शुम्भति; but दृफति of दृफँ. */
    private fun trmphadi(context: DerivationState): dev.panini.derivation.DerivationTerm? {
        if (sutra in context.appliedSutras || "6.4.24" !in context.appliedSutras) return null
        val index = context.terms.indexOfFirst { it.kind == dev.panini.derivation.TermKind.DHATU && it.gana == dev.panini.core.DhatuGana.TUDADI }
        val root = context.terms.getOrNull(index) ?: return null
        if (context.terms.getOrNull(index + 1)?.matchesUpadesha("श") != true) return null
        val upadesha = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: return null
        return root.takeIf { upadesha.endsWith("न्फँ") || upadesha.endsWith("न्भँ") }
    }

    override fun matches(context: DerivationState) =
        trmphadi(context) != null || context.rootBefore(stems.keys, setOf("श"))?.let { context.notYetApplied(it, sutra) } == true
    override fun apply(context: DerivationState): DerivationChange {
        trmphadi(context)?.let { root -> return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex,
            listOf(dev.panini.shiksha.Vyanjana.MA, root.varnas.last()), sutra), "7.1.59 (vārttika) adds नुम् to a तृम्फादि root before श.") }
        val root = requireNotNull(context.rootBefore(stems.keys, setOf("श")))
        return DerivationChange(context.replaceTermVarnaRange(root.id, 0, root.varnas.size, stems.getValue(root.varnas), emptyMap(), sutra),
            "7.1.59 adds the nasal before the root's final consonant before श.")
    }
}
