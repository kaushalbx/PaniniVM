package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.derivation.*
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.*

/** 7.3.82 मिदेर्गुणः: मिद् takes guṇa before a śit affix, even the ṅit श्यन्: मेद्यति. */
object MiderGunahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.82", text = "मिदेर्गुणः",
    hindiExplanation = "मिद् धातु के इक् को शित् प्रत्यय परे गुण होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 3, optional = false, kramaValue = 730082,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private val mid = listOf(Vyanjana.MA, Svara.I, Vyanjana.DA)

    private fun root(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val root = context.terms.getOrNull(index) ?: return null
        if (root.varnas != mid || root.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } != "ञिमिदाँ") return null
        return root.takeIf { context.terms.getOrNull(index + 1)?.upadesha in setOf("शप्", "श्यन्") }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange =
        DerivationChange(context.replaceTermVarna(requireNotNull(root(context)).id, 1, listOf(Svara.E), sutra),
            "7.3.82 gives मिद् guṇa before a śit affix.")
}
