package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.83 ईदासः: after आस् the आन of शानच् begins with ई: आसीनो यजते. By 1.1.54 the change stated after आस् falls on the first sound of what follows.
 */
object IdAsahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.83",
    text = "ईदासः",
    hindiExplanation = "आस् धातु के बाद आन के आदि आकार को ईकार होता है: आसीन।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720083,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private fun ana(state: DerivationState) = state.terms.zipWithNext().firstOrNull { (root, affix) -> root.kind == TermKind.DHATU && root.sourceDhatuId == "02.0011" &&
        affix.upadesha == "शानच्" && affix.varnas == listOf(Svara.AA, Vyanjana.NA, Svara.A) }?.second

    override fun matches(context: DerivationState) = ana(context) != null
    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(requireNotNull(ana(context)).id, 0, listOf(Svara.II), sutra), "7.2.83 gives ईन for आन after आस्.")
}
