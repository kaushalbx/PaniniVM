package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 7.1.34 आत औ णलः: णल् after an aṅga ending in आ becomes औ; 6.1.88 then gives ददौ, तस्थौ, जगौ. */
object AtaAuNalahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.34", text = "आत औ णलः",
    hindiExplanation = "आकारान्त अङ्ग से परे णल् को औ आदेश होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 1, optional = false, kramaValue = 710034,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun target(context: DerivationState): Int? {
        val stem = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        if (stem < 0 || context.terms[stem].varnas.lastOrNull() != Svara.AA) return null
        val next = stem + 1
        val affix = context.terms.getOrNull(next) ?: return null
        return next.takeIf { affix.kind == TermKind.PRATYAYA && affix.upadesha == "णल्" && affix.varnas != listOf(Svara.AU) }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val affix = context.terms[requireNotNull(target(context))]
        return DerivationChange(
            context.replaceTermVarnaRange(affix.id, 0, affix.varnas.size, listOf(Svara.AU), emptyMap(), sutra),
            "7.1.34 replaces णल् with औ after the आ-final aṅga.")
    }
}
